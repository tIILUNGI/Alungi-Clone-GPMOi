package com.example.portal.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.RequiredArgsConstructor;

/**
 * Exposes the certificate-related storage directories via HTTP so generated
 * assets (PDFs, previews) can be downloaded by admins and candidates.
 */
@Configuration
@RequiredArgsConstructor
public class FileStorageWebConfig implements WebMvcConfigurer {

    private final AppProperties appProperties;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        AppProperties.FileStorage storage = appProperties.getFileStorage();
        if (storage == null || !StringUtils.hasText(storage.getPublicBaseUrl())) {
            return;
        }

        String publicBase = storage.getPublicBaseUrl();
        if (!publicBase.endsWith("/**")) {
            if (publicBase.endsWith("/")) {
                publicBase = publicBase + "**";
            } else {
                publicBase = publicBase + "/**";
            }
        }

    Path basePath = Paths.get(storage.getBasePath()).toAbsolutePath().normalize();
    String resourceLocation = basePath.toUri().toString();
    if (!resourceLocation.endsWith("/")) {
        resourceLocation = resourceLocation + "/";
    }

    registry.addResourceHandler(publicBase)
        .addResourceLocations(resourceLocation)
                .setCachePeriod(3600);
    }
}
