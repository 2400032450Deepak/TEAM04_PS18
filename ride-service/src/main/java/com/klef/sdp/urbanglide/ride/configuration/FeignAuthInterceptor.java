package com.klef.sdp.urbanglide.ride.configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Feign interceptor that forwards the incoming JWT Bearer token to all
 * outgoing inter-service Feign calls (Ride → Driver, Ride → Payment).
 *
 * This ensures that downstream services (driver-service, payment-service)
 * can validate the same token that the end-user originally sent.
 */
@Configuration
public class FeignAuthInterceptor implements RequestInterceptor
{
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";

    @Override
    public void apply(RequestTemplate template)
    {
        // Grab the current HTTP request from the thread-local context
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes == null)
        {
            // No active HTTP request context (e.g. background thread) — skip
            return;
        }

        HttpServletRequest request = attributes.getRequest();
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);

        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX))
        {
            // Forward the exact same Authorization header to the downstream service
            template.header(AUTHORIZATION_HEADER, authHeader);
        }
    }

    /**
     * Register this interceptor as a Spring bean so OpenFeign picks it up
     * globally for all FeignClient calls in this service.
     */
    @Bean
    public RequestInterceptor feignAuthInterceptor()
    {
        return new FeignAuthInterceptor();
    }
}
