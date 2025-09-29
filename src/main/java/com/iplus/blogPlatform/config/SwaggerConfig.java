package com.iplus.blogPlatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
		 @Bean
		    public OpenAPI customOpenAPI() {
		        return new OpenAPI()
		                .info(new Info()
		                        .title("Bloging API ")
		                        .description("\"This is the API documentation for the Blog Platform project. It allows you to interact with the Post and Comment management APIs.\"")
		                        .version("1.0.0"));
		    }
}
