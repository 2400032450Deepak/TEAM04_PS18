package com.klef.sdp.urbanglide.gateway.configuration;

import com.klef.sdp.urbanglide.gateway.filter.JwtAuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Registers the JWT interceptor with Spring MVC so it fires on every
 * request that reaches the gateway before it is proxied downstream.
 */
@Configuration
public class GatewayWebConfig implements WebMvcConfigurer
{
    @Autowired
    private JwtAuthInterceptor jwtAuthInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry)
    {
        registry.addInterceptor(jwtAuthInterceptor)
                // Apply to every route the gateway proxies
                .addPathPatterns("/**");
    }
}
