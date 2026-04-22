package com.example.portal.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "app.locale")
public class LocaleProperties {
    /** Supported language tags (e.g. en, pt). */
    private List<String> supported = List.of("en", "pt");
    /** Default locale language tag. */
    private String fallback = "en";

    public List<String> getSupported() { return supported; }
    public void setSupported(List<String> supported) { this.supported = supported; }
    public String getFallback() { return fallback; }
    public void setFallback(String fallback) { this.fallback = fallback; }
}
