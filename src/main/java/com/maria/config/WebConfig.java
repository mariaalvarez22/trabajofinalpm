package com.maria.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Esta configuración le dice a Spring: 
        // "Cuando alguien pida algo que empiece por /uploads/, 
        // búscalo en mi carpeta del escritorio"
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:C:/Users/HP/Desktop/cacharela_fotos/");
    }
}