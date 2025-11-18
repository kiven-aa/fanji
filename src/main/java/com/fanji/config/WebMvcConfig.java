package com.fanji.config;

import com.fanji.interceptor.JwtAuthenticationInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring MVC 配置：注册拦截器、配置路径规则
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private JwtAuthenticationInterceptor jwtInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/api/**") // 拦截所有 /api 前缀的接口（受保护接口）
                .excludePathPatterns(
                        "/api/user/login", // 放行登录接口（无需 Token）
                        "/api/user/register", // 放行注册接口（无需 Token）
                        "/api/swagger-ui.html", // 放行 Swagger UI
                        "/api/swagger-ui/**",
                        "/api/v3/api-docs/**" // 放行 Swagger 接口元数据
                );
    }
}