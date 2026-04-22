package com.example.portal.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    
    private Frontend frontend = new Frontend();
    private Mail mail = new Mail();
    private FileStorage fileStorage = new FileStorage();
    
    @Data
    public static class Frontend {
        private String url = "http://localhost:5173";
    }
    
    @Data
    public static class Mail {
        private boolean enabled = false;
        private String from = "noreply@pmoglobal.com";
    }

    @Data
    public static class FileStorage {
        private String basePath = "./uploads";
        private String publicBaseUrl = "/files";
        private String certificatesDir = "certificates";
        private String templatesDir = "templates";
        private String templatePreviewsDir = "template-previews";
    }
}