package com.example.portal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class AsyncConfig {
    @Bean(name = "mailExecutor")
    public ExecutorService mailExecutor(){
        return Executors.newFixedThreadPool(2, r -> {
            Thread t = new Thread(r);
            t.setName("mail-exec-"+t.getId());
            t.setDaemon(true);
            return t;
        });
    }
}
