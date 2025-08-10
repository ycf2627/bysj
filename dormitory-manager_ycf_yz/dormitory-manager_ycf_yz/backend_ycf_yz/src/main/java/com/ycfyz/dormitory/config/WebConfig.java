package com.ycfyz.dormitory.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

        @Override
        public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                                .allowedOriginPatterns("*")
                                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                                .allowedHeaders("*")
                                .allowCredentials(true);
        }

        // @Override
        // public void addInterceptors(InterceptorRegistry registry) {
        // registry.addInterceptor(jwtInterceptor)
        // .addPathPatterns("/api/**")
        // .excludePathPatterns(
        // "/api/admins/login",
        // "/api/admins/register",
        // "/api/auth/student/login",
        // "/error",
        // "/api/swagger-ui.html",
        // "/api/swagger-resources/**",
        // "/api/v2/api-docs",
        // "/api/webjars/**");
        // }
}