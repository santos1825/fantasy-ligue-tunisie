package tn.fpl.gateway;

import java.util.*;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.*;
import org.springframework.security.web.server.SecurityWebFilterChain;

/** Vérifie le JWT Keycloak ; seul un ADMIN peut modifier les joueurs. */
@Configuration
public class SecurityConfig {
    @Bean
    SecurityWebFilterChain chain(ServerHttpSecurity http) {
        var converter = new JwtAuthenticationConverter();
        // Les rôles Keycloak se trouvent dans le claim realm_access.roles
        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
            Map<String, Object> access = jwt.getClaimAsMap("realm_access");
            List<GrantedAuthority> result = new ArrayList<>();
            if (access != null && access.get("roles") instanceof List<?> roles)
                roles.forEach(r -> result.add(new SimpleGrantedAuthority("ROLE_" + r)));
            return result;
        });
        return http.csrf(ServerHttpSecurity.CsrfSpec::disable)
            .authorizeExchange(a -> a
                .pathMatchers("/", "/index.html", "/favicon.ico").permitAll()
                .pathMatchers(HttpMethod.POST, "/player-service/**").hasRole("ADMIN")
                .pathMatchers(HttpMethod.PUT, "/player-service/**").hasRole("ADMIN")
                .anyExchange().authenticated())
            .oauth2ResourceServer(o -> o.jwt(j -> j.jwtAuthenticationConverter(new ReactiveJwtAuthenticationConverterAdapter(converter))))
            .build();
    }
}
