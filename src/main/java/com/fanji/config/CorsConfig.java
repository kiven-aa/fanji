package com.fanji.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        System.out.printf("cord working");
        // 1. 允许具体的前端域名（开发环境是 http://localhost:5173）
        config.addAllowedOrigin("http://localhost:5173");
        // 2. 允许所有请求头（包含 Authorization 等自定义头）
        config.addAllowedHeader("*");
        // 3. 允许所有请求方法（GET/POST/PUT/DELETE/OPTIONS 等）
        config.addAllowedMethod("*");
        // 4. 允许携带凭证（Cookie 等，与前端 withCredentials 对应）
        config.setAllowCredentials(true);
        // 5. 预检请求缓存时间（减少重复预检）
        config.setMaxAge(3600L);

        // 对所有接口生效
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}