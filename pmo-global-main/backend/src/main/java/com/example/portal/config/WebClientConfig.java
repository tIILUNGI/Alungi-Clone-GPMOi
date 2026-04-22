package com.example.portal.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestTemplate;

/**
 * Configuração para componentes de cliente HTTP e processamento de JSON
 */
@Configuration
public class WebClientConfig {
    
    /**
     * Bean para RestTemplate usado em integrações com serviços externos
     * como provedores de pagamento
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    
    /**
     * Bean para ObjectMapper usado em serialização e deserialização de JSON
     */
    @Bean
    @Primary
    public ObjectMapper objectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.getSerializerProvider().setNullKeySerializer(new com.fasterxml.jackson.databind.ser.std.ToStringSerializer());
        return objectMapper;
    }
}