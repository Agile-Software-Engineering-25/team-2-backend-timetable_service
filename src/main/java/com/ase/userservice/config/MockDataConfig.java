package com.ase.userservice.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

@Configuration
@ConditionalOnProperty(prefix = "mock", name = "enabled", havingValue = "true")
public class MockDataConfig {

    @Bean
    public Map<String, Object> mockData(ObjectMapper objectMapper) throws IOException {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("mock/mock-data.json")) {
            if (is == null) {
                throw new IOException("mock-data.json not found in resources/mock/");
            }
            return objectMapper.readValue(is, new TypeReference<>() {});
        }
    }
}
