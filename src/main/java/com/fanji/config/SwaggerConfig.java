package com.fanji.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    /**
     * 配置 Swagger 文档基本信息
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // 文档基本信息（标题、描述、版本、作者、许可证等）
                .info(new Info()
                        .title("凡记 - 接口文档") // 文档标题
                        .description("基于 SpringDoc-OpenAPI（Swagger 3.0）的接口文档，包含所有业务接口的请求参数、返回结果说明") // 文档描述
                        .version("v1.0.0") // 项目版本
                        // 作者信息（可选）
                        .contact(new Contact()
                                .name("zjf")
                                .email("")
                                .url("")) // 可选，个人/项目地址
                        // 许可证信息（可选）
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}