package me.parkjaewan.mediqbackend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        // AI 서버와의 REST API 통신을 담당하는 빈을 생성합니다.
        return new RestTemplate();
    }
}