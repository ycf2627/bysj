package com.ycfyz.dormitory.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("宿舍管理系统API文档")
                        .description("宿舍管理系统后端接口文档")
                        .version("1.0")
                        .contact(new Contact()
                                .name("YCF")
                                .url("http://localhost:8080")
                                .email("ycf@example.com")));
    }
}