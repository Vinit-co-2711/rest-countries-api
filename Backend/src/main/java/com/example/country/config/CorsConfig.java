package com.example.country.config;

import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer () {
			public void corsMapping(CorsRegistry registry) {
				registry.addMapping("api/**")
				.allowedOrigins("http://localhost:8080")
				.allowedMethods("GET")
				.allowedHeaders("*");
			}
		};
	}
}
