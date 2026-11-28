package com.klef.sdp.urbanglide.payment.configuration;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Swagger UI stays publicly viewable, but adds the "Authorize" button so a
 * JWT can be pasted in. Every API call is then sent with
 * "Authorization: Bearer <token>" and verified by JwtFilter.
 */
@Configuration
public class OpenApiConfig
{
    private static final String SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI customOpenAPI()
    {
        SecurityScheme securityScheme = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .in(SecurityScheme.In.HEADER)
                .name("Authorization");

        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes(SCHEME_NAME, securityScheme))
                .security(List.of(new SecurityRequirement().addList(SCHEME_NAME)))
                .info(new Info()
                        .title("Payment Service API")
                        .version("1.0")
                        .description("REST API Documentation")
                        .contact(new Contact()
                                .name("KLUniversity")
                                .email("demo@kluniversity.in")));
    }
}
