package com.example.portal.certificate.service;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.Normalizer;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Stream;

import javax.imageio.ImageIO;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFPictureData;
import org.apache.poi.xslf.usermodel.XSLFPictureShape;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTable;
import org.apache.poi.xslf.usermodel.XSLFTextParagraph;
import org.apache.poi.xslf.usermodel.XSLFTextRun;
import org.apache.poi.xslf.usermodel.XSLFTextShape;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.example.portal.certificate.Certificate;
import com.example.portal.certificate.CertificateTemplate;
import com.example.portal.config.AppProperties;
import com.example.portal.exception.BadRequestException;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import lombok.Builder;
import lombok.Value;

@Service
public class CertificateAssetService {

    private static final String QR_PLACEHOLDER_NAME = "QR_CODE_PLACEHOLDER";
    private static final String VERIFY_BASE_URL = "https://gpmoi.org/certification/verify?code=";
    private static final int QR_CODE_SIZE = 512;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
        private static final int MAX_DISPLAY_NAME_LENGTH = 26;
        private static final Set<String> NAME_CONNECTORS = Set.of(
            "da", "de", "di", "do", "dos", "das", "del", "della", "van", "von"
        );

    private final Path basePath;
    private final String certificatesDir;
    @org.springframework.beans.factory.annotation.Value("${app.upload.base-url:http://localhost:8080}")
    private String uploadBaseUrl;

    public CertificateAssetService(AppProperties appProperties) {
        AppProperties.FileStorage storage = appProperties.getFileStorage();
        this.basePath = Paths.get(storage.getBasePath()).toAbsolutePath().normalize();
        this.certificatesDir = storage.getCertificatesDir();
    }

    public GeneratedAssets generateAssets(Certificate certificate, CertificateTemplate template) {
        if (!StringUtils.hasText(template.getPptxPath())) {
            throw new BadRequestException("Template de certificado não possui arquivo PPTX armazenado");
        }

        Path templatePath = basePath.resolve(template.getPptxPath()).normalize();
        if (!Files.exists(templatePath)) {
            throw new BadRequestException("Arquivo de template não encontrado em disco");
        }

        long assetVersion = certificate.getAssetVersion() != null ? certificate.getAssetVersion() + 1 : 1L;
        Path certificateDir = basePath.resolve(certificatesDir)
                .resolve(certificate.getCertification().getId())
                .resolve(certificate.getId())
                .normalize();
        try {
            Files.createDirectories(certificateDir);
        } catch (IOException e) {
            throw new BadRequestException("Não foi possível preparar diretório para certificados", e);
        }

        String baseFileName = normalizeForFileName(certificate.getSerialNumber()) + "-" + UUID.randomUUID();
        Path pngPath = certificateDir.resolve(baseFileName + ".png");
        Path pdfPath = certificateDir.resolve(baseFileName + ".pdf");

        try (XMLSlideShow slideShow = new XMLSlideShow(Files.newInputStream(templatePath))) {
            byte[] qrCodeImage = generateQrCodeImage(certificate.getVerificationCode());
            List<Rectangle2D> qrAnchors = new ArrayList<>();
            replacePlaceholders(slideShow, buildPlaceholderValues(certificate), qrAnchors);

            BufferedImage image = renderSlideToImage(slideShow, qrAnchors, qrCodeImage);
            ImageIO.write(image, "png", pngPath.toFile());

            createPdfFromImage(image, pdfPath);

            String relativePng = relativize(pngPath);
            String relativePdf = relativize(pdfPath);
            return GeneratedAssets.builder()
                    .assetVersion(assetVersion)
                    .pdfPath(relativePdf)
                    .previewPath(relativePng)
                    .pdfUrl(buildPublicUrl(relativePdf))
                    .previewUrl(buildPublicUrl(relativePng))
                    .build();
        } catch (IOException e) {
            throw new BadRequestException("Falha ao gerar artefatos do certificado", e);
        }
    }

    private Map<String, String> buildPlaceholderValues(Certificate certificate) {
        Map<String, String> values = new HashMap<>();
        values.put("{{CANDIDATE_NAME}}", abbreviateCandidateName(certificate.getUser().getName()));
        values.put("{{CERT_NUMBER}}", certificate.getSerialNumber());
        values.put("{{ISSUE_DATE}}", formatCertificateDate(certificate.getIssueDate()));
        values.put("{{EXPIRE_DATE}}", formatCertificateDate(certificate.getExpireDate()));
        values.put("{{VERIFICATION_CODE}}", certificate.getVerificationCode());
        values.put("{{VERIFICATION_URL}}", buildVerificationUrl(certificate.getVerificationCode()));
        return values;
    }

    // Abbreviate long candidate names to keep certificate layout stable.
    private String abbreviateCandidateName(String name) {
        if (!StringUtils.hasText(name)) {
            return "";
        }

        String normalized = name.trim().replaceAll("\\s+", " ");
        if (normalized.length() <= MAX_DISPLAY_NAME_LENGTH) {
            return normalized;
        }

        String[] parts = normalized.split(" ");
        if (parts.length <= 2) {
            return truncateRight(normalized);
        }

        String candidate = rebuildWithAbbreviations(parts, false);
        if (candidate.length() <= MAX_DISPLAY_NAME_LENGTH) {
            return candidate;
        }

        candidate = rebuildWithAbbreviations(parts, true);
        if (candidate.length() <= MAX_DISPLAY_NAME_LENGTH) {
            return candidate;
        }

        String firstAndLast = parts[0] + " " + parts[parts.length - 1];
        if (firstAndLast.length() <= MAX_DISPLAY_NAME_LENGTH) {
            return firstAndLast;
        }

        return truncateRight(firstAndLast);
    }

    private String rebuildWithAbbreviations(String[] parts, boolean dropConnectors) {
        if (parts.length < 2) {
            return String.join(" ", parts);
        }

        StringBuilder builder = new StringBuilder(parts[0]);
        for (int i = 1; i < parts.length - 1; i++) {
            String part = parts[i];
            if (!StringUtils.hasText(part)) {
                continue;
            }
            if (isConnector(part)) {
                if (dropConnectors) {
                    continue;
                }
                builder.append(' ').append(part);
            } else {
                builder.append(' ').append(Character.toUpperCase(part.charAt(0))).append('.');
            }
        }
        builder.append(' ').append(parts[parts.length - 1]);
        return builder.toString().replaceAll("\\s+", " ").trim();
    }

    private boolean isConnector(String value) {
        if (!StringUtils.hasText(value)) {
            return false;
        }
        return NAME_CONNECTORS.contains(value.toLowerCase(Locale.ROOT));
    }

    private String truncateRight(String value) {
        if (!StringUtils.hasText(value) || value.length() <= MAX_DISPLAY_NAME_LENGTH) {
            return value;
        }
        int limit = Math.max(MAX_DISPLAY_NAME_LENGTH - 3, 1);
        String truncated = value.substring(0, Math.min(limit, value.length())).trim();
        return truncated + "...";
    }

    private void replacePlaceholders(XMLSlideShow slideShow, Map<String, String> replacements, List<Rectangle2D> qrAnchors) {
        for (XSLFSlide slide : slideShow.getSlides()) {
            for (XSLFShape shape : slide.getShapes()) {
                processShape(shape, replacements, qrAnchors);
            }
        }
    }

    private void processShape(XSLFShape shape, Map<String, String> replacements, List<Rectangle2D> qrAnchors) {
        if (shape instanceof XSLFTextShape textShape) {
            replaceInTextShape(textShape, replacements);
        } else if (shape instanceof XSLFGroupShape groupShape) {
            for (XSLFShape nested : groupShape.getShapes()) {
                processShape(nested, replacements, qrAnchors);
            }
        } else if (shape instanceof XSLFTable table) {
            table.getRows().forEach(row -> row.getCells().forEach(cell ->
                cell.getTextParagraphs().forEach(paragraph -> replaceInParagraph(paragraph, replacements))
            ));
        } else if (shape instanceof XSLFPictureShape pictureShape) {
            captureQrPlaceholder(pictureShape, qrAnchors);
        }
    }

    private void replaceInTextShape(XSLFTextShape textShape, Map<String, String> replacements) {
        for (XSLFTextParagraph paragraph : textShape.getTextParagraphs()) {
            replaceInParagraph(paragraph, replacements);
        }
    }

    private void captureQrPlaceholder(XSLFPictureShape pictureShape, List<Rectangle2D> qrAnchors) {
        String shapeName = pictureShape.getShapeName();
        if (!StringUtils.hasText(shapeName)) {
            shapeName = "";
        }

        if (!isQrPlaceholderShape(pictureShape, shapeName)) {
            return;
        }

        Rectangle2D anchor = pictureShape.getAnchor();
        if (anchor != null) {
            qrAnchors.add(anchor);
        }
    }

    private boolean isQrPlaceholderShape(XSLFPictureShape pictureShape, String shapeName) {
        String normalizedName = StringUtils.hasText(shapeName) ? shapeName.trim() : "";
        if (matchesPlaceholder(normalizedName)) {
            return true;
        }

        XSLFPictureData pictureData = pictureShape.getPictureData();
        if (pictureData != null && pictureData.getFileName() != null) {
            String fileName = pictureData.getFileName();
            if (fileName.toUpperCase(Locale.ENGLISH).contains("QR") && fileName.toUpperCase(Locale.ENGLISH).contains("PLACEHOLDER")) {
                return true;
            }
        }
        return false;
    }

    private boolean matchesPlaceholder(String value) {
        if (!StringUtils.hasText(value)) {
            return false;
        }
        String normalized = value.replaceAll("[\n\r]", " ");
        String compact = normalized.replaceAll("[\\s-_]", "");
        String target = QR_PLACEHOLDER_NAME.replaceAll("_", "");
        return QR_PLACEHOLDER_NAME.equalsIgnoreCase(normalized)
                || compact.equalsIgnoreCase(target)
                || normalized.toUpperCase(Locale.ENGLISH).contains("QR") && normalized.toUpperCase(Locale.ENGLISH).contains("PLACEHOLDER");
    }

    private void replaceInParagraph(XSLFTextParagraph paragraph, Map<String, String> replacements) {
        String text = paragraph.getText();
        if (!StringUtils.hasText(text)) {
            return;
        }

        String updated = text;
        boolean changed = false;
        for (Map.Entry<String, String> entry : replacements.entrySet()) {
            if (updated.contains(entry.getKey())) {
                updated = updated.replace(entry.getKey(), entry.getValue());
                changed = true;
            }
        }

        if (!changed) {
            return;
        }

        List<XSLFTextRun> runs = paragraph.getTextRuns();
        if (runs.isEmpty()) {
            XSLFTextRun newRun = paragraph.addNewTextRun();
            newRun.setText(updated);
            return;
        }

        XSLFTextRun targetRun = runs.stream()
            .filter(run -> {
                String runText = run.getRawText();
                if (!StringUtils.hasText(runText)) {
                    return false;
                }
                for (String placeholder : replacements.keySet()) {
                    if (runText.contains(placeholder)) {
                        return true;
                    }
                }
                return false;
            })
            .findFirst()
            .orElse(runs.get(0));

        targetRun.setText(updated);

        for (int i = runs.size() - 1; i >= 0; i--) {
            if (runs.get(i) == targetRun) {
                continue;
            }
            paragraph.removeTextRun(runs.get(i));
        }
    }

    private BufferedImage renderSlideToImage(XMLSlideShow slideShow, List<Rectangle2D> qrAnchors, byte[] qrImageBytes) {
        var pageSize = slideShow.getPageSize();
        int width = Math.max(pageSize.width, 1);
        int height = Math.max(pageSize.height, 1);
        int scale = 3;

        if (slideShow.getSlides().isEmpty()) {
            throw new BadRequestException("Template de certificado não possui slides");
        }

        BufferedImage img = new BufferedImage(width * scale, height * scale, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = img.createGraphics();
        try {
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            graphics.setPaint(Color.WHITE);
            graphics.fillRect(0, 0, width * scale, height * scale);
            AffineTransform transform = graphics.getTransform();
            transform.scale(scale, scale);
            graphics.setTransform(transform);
            slideShow.getSlides().get(0).draw(graphics);

            drawQrCodeOverlay(graphics, qrAnchors, qrImageBytes);
        } finally {
            graphics.dispose();
        }
        return img;
    }

    private void drawQrCodeOverlay(Graphics2D graphics, List<Rectangle2D> qrAnchors, byte[] qrImageBytes) {
        if (qrAnchors == null || qrAnchors.isEmpty()) {
            return;
        }
        if (qrImageBytes == null || qrImageBytes.length == 0) {
            return;
        }

        BufferedImage qrImage;
        try {
            qrImage = ImageIO.read(new ByteArrayInputStream(qrImageBytes));
        } catch (IOException e) {
            throw new BadRequestException("Não foi possível renderizar o QR code no certificado", e);
        }
        if (qrImage == null) {
            return;
        }

        for (Rectangle2D anchor : qrAnchors) {
            if (anchor == null || anchor.getWidth() <= 0 || anchor.getHeight() <= 0) {
                continue;
            }
            double x = anchor.getX();
            double y = anchor.getY();
            double width = anchor.getWidth();
            double height = anchor.getHeight();

            double scaleFactor = 1.04;
            double newWidth = width * scaleFactor;
            double newHeight = height * scaleFactor;
            double offsetX = (newWidth - width) / 2;
            double offsetY = (newHeight - height) / 2;

            int drawX = (int) Math.round(x - offsetX);
            int drawY = (int) Math.round(y - offsetY);
            int drawWidth = (int) Math.round(newWidth);
            int drawHeight = (int) Math.round(newHeight);

            graphics.drawImage(qrImage, drawX, drawY, drawWidth, drawHeight, null);
        }
    }

    private void createPdfFromImage(BufferedImage image, Path pdfPath) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(new PDRectangle(image.getWidth(), image.getHeight()));
            document.addPage(page);

            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            PDImageXObject pdImage = PDImageXObject.createFromByteArray(document, baos.toByteArray(), "certificate");

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.drawImage(pdImage, 0, 0, image.getWidth(), image.getHeight());
            }
            document.save(pdfPath.toFile());
        }
    }

    private String relativize(Path path) {
        Path relative = basePath.relativize(path.toAbsolutePath().normalize());
        return Stream.of(relative.toString().split("\\\\|/"))
                .filter(StringUtils::hasText)
                .reduce((a, b) -> a + "/" + b)
                .orElse(relative.toString());
    }

    private String buildPublicUrl(String relativePath) {
        if (!StringUtils.hasText(relativePath)) {
            return null;
        }
        String sanitizedPath = relativePath.startsWith("/") ? relativePath.substring(1) : relativePath;
        String base = StringUtils.hasText(uploadBaseUrl) ? uploadBaseUrl : "";
        if (base.endsWith("/")) {
            base = base.substring(0, base.length() - 1);
        }
        return base + "/api/uploads/storage/" + sanitizedPath;
    }

    private String normalizeForFileName(String input) {
        if (!StringUtils.hasText(input)) {
            return "certificate";
        }
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "");
        return normalized.replaceAll("[^a-zA-Z0-9-_]", "-");
    }

    private String formatCertificateDate(TemporalAccessor date) {
        if (date == null) {
            return "";
        }
        return DATE_FORMATTER.format(date).toUpperCase(Locale.ENGLISH);
    }

    private byte[] generateQrCodeImage(String verificationCode) {
        if (!StringUtils.hasText(verificationCode)) {
            return new byte[0];
        }

        String url = buildVerificationUrl(verificationCode);
        QRCodeWriter writer = new QRCodeWriter();
        try {
            BitMatrix matrix = writer.encode(url, BarcodeFormat.QR_CODE, QR_CODE_SIZE, QR_CODE_SIZE);
            try (java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream()) {
                MatrixToImageWriter.writeToStream(matrix, "PNG", baos);
                return baos.toByteArray();
            }
        } catch (WriterException | IOException e) {
            throw new BadRequestException("Falha ao gerar o código QR para o certificado", e);
        }
    }

    private String buildVerificationUrl(String verificationCode) {
        String encoded = URLEncoder.encode(verificationCode, StandardCharsets.UTF_8);
        return VERIFY_BASE_URL + encoded;
    }

    @Value
    @Builder
    public static class GeneratedAssets {
        Long assetVersion;
        String pdfPath;
        String previewPath;
        String pdfUrl;
        String previewUrl;
    }
}
