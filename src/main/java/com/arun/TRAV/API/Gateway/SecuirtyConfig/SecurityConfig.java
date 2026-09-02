package com.arun.TRAV.API.Gateway.SecuirtyConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import com.arun.TRAV.API.Gateway.SecuirtyConfig.JWTAuthConverter;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity serverHttpSecurity){
        return
                serverHttpSecurity
                        .csrf(csrf -> csrf.disable())
                        .authorizeExchange( exchange -> {
                            exchange.pathMatchers(
                                    "/auth/**",
                                            "/customer/create",
                                            "/user/create"
                                    ).permitAll()
                                    .pathMatchers("/admin/**").hasRole("ADMIN")
                                    .pathMatchers("/driver/**").hasRole("DRIVER")
                                    .pathMatchers("/mechanic/**").hasRole("MECHANIC")
                                    .anyExchange().authenticated();
                        })
                        .oauth2ResourceServer(oauth2 -> {
                            oauth2.jwt(jwt ->
                                    jwt.jwtAuthenticationConverter(
                                            new JWTAuthConverter()
                                    )
                            );
                        })

                        .build();
    }
}
