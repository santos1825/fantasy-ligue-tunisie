package tn.fpl.team;

import feign.RequestInterceptor;
import org.springframework.context.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

@Configuration
public class FeignConfig {
    /** Propage le JWT de l'utilisateur à player-service. */
    @Bean
    RequestInterceptor tokenRelay() {
        return request -> {
            if (SecurityContextHolder.getContext().getAuthentication() instanceof JwtAuthenticationToken auth)
                request.header("Authorization", "Bearer " + auth.getToken().getTokenValue());
        };
    }
}
