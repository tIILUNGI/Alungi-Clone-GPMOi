package com.example.portal.config.seed;

import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.exam.ExamTemplate;
import com.example.portal.exam.repository.ExamTemplateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Seeder para criar templates de exame para cada certificação
 * Templates definem a estrutura e configuração padrão dos exames
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class ExamTemplateSeeder {

    private final ExamTemplateRepository examTemplateRepository;
    private final CertificationRepository certificationRepository;

    @Bean
    @Order(3)
    @Profile({"dev"})
    public CommandLineRunner seedExamTemplates() {
        return args -> {
            log.info("Iniciando seed de templates de exame...");

            if (examTemplateRepository.count() > 0) {
                log.info("Seed de templates ignorado. Banco já possui templates.");
                return;
            }

            List<ExamTemplate> templates = new ArrayList<>();

            // CI-PMO - Certified Integrated PMO
            createTemplate("44f1ba01-e958-486a-a556-19d623366238", "CI-PMO-V1", 
                60, // 60 minutos de duração
                15  // 15 questões
            ).ifPresent(templates::add);

            // QP-PMO - Qualified PMO Practitioner
            createTemplate("8c7d2c0c-2900-4015-b891-e56c9e079921", "QP-PMO-V1",
                45, // 45 minutos
                12  // 12 questões
            ).ifPresent(templates::add);

            // EP-PMO - Expert PMO
            createTemplate("6c4adb70-ee1f-41a1-8347-5b2b4064fdc9", "EP-PMO-V1",
                50, // 50 minutos
                13  // 13 questões
            ).ifPresent(templates::add);

            // CPMO-A - Certified PMO Architect
            createTemplate("77bf6b2b-6de9-4b9a-b9ac-704d90a35fb5", "CPMO-A-V1",
                40, // 40 minutos
                10  // 10 questões
            ).ifPresent(templates::add);

            // CR-PMO - Certified Resilient PMO
            createTemplate("38faf6d1-f7ca-49d3-a8c3-f154f1d6c69b", "CR-PMO-V1",
                45, // 45 minutos
                12  // 12 questões
            ).ifPresent(templates::add);

            // PS-PMO - PMO Strategy Professional
            createTemplate("ef6679ab-6166-4ccc-aacc-7d6eafaf85f9", "PS-PMO-V1",
                50, // 50 minutos
                14  // 14 questões
            ).ifPresent(templates::add);

            // AI-PMO - AI-Enhanced PMO Specialist
            createTemplate("83787ba0-8229-4e3d-a37f-a9926a72475c", "AI-PMO-V1",
                55, // 55 minutos
                15  // 15 questões
            ).ifPresent(templates::add);

            if (templates.isEmpty()) {
                log.warn("Nenhum template criado porque as certificações necessárias não foram encontradas.");
                return;
            }

            examTemplateRepository.saveAll(templates);
            log.info("Seed de templates de exame concluído. {} templates criados.", templates.size());
        };
    }

    /**
     * Cria um template de exame para uma certificação específica
     * 
     * @param certificationId ID da certificação
     * @param versionNumber Número da versão do template (ex: "V1", "V2")
     * @param durationMinutes Duração do exame em minutos
     * @param questionCount Número total de questões no exame
     * @return Optional contendo o template criado, ou empty se a certificação não existir
     */
    private Optional<ExamTemplate> createTemplate(
        String certificationId,
        String versionNumber,
        int durationMinutes,
        int questionCount
    ) {
        Optional<Certification> certificationOpt = certificationRepository.findById(certificationId);
        
        if (certificationOpt.isEmpty()) {
            log.warn("Certificação com ID {} não encontrada para criar template", certificationId);
            return Optional.empty();
        }

        Certification certification = certificationOpt.get();
        String certCode = certification.getCode();

        ExamTemplate template = ExamTemplate.builder()
            .certification(certification)
            .versionNumber(versionNumber)
            .name(String.format("Exame %s - %s", certCode, versionNumber))
            .description(String.format(
                "Template de exame para a certificação %s. " +
                "Este exame avalia o conhecimento e competências necessárias para obter a certificação %s.",
                certification.getTitle(),
                certCode
            ))
            .durationMinutes(durationMinutes)
            .totalQuestions(questionCount)
            .randomizeQuestions(true) // Embaralha questões para cada tentativa
            .randomizeOptions(true)    // Embaralha opções de resposta
            .allowReview(true)       // Permite revisar respostas durante o exame
            .allowFlagging(true)     // Permite marcar questões para revisão
            .maxAttempts(3)          // Máximo de 3 tentativas
            .active(true)
            .build();

        log.info("Template criado: {} para certificação {}", template.getName(), certCode);
        return Optional.of(template);
    }
}
