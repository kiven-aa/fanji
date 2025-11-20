package com.fanji.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Arrays;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        // 1. 配置 CORS 规则
        CorsConfiguration config = new CorsConfiguration();

        // 允许的前端源（必须指定具体域名，不能用 *，否则无法携带 Cookie/Token）
        config.setAllowedOrigins(Arrays.asList("http://localhost:5173")); // 前端开发环境域名+端口

        // 允许的 HTTP 方法（GET/POST/PUT/DELETE/OPTIONS 等）
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // 允许的请求头（必须包含 Authorization，因为前端要带 JWT Token）
        config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "Accept"));

        // 允许携带凭证（Cookie/Token，前后端一致才生效）
        config.setAllowCredentials(true);

        // 预检请求缓存时间（3600 秒 = 1 小时，减少预检请求次数）
        config.setMaxAge(3600L);

        // 2. 配置哪些路径生效（/** 表示所有路径）
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }
}