package com.arun.AuthServer.EndPoints;

import com.arun.AuthServer.DTO.CustomUserDetailsDTO;
import com.arun.AuthServer.DTO.CustomerCustomUserDetailsDTO;
import com.arun.AuthServer.SecurityConfig.JWTService;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
public class Logging {

    private final ReactiveAuthenticationManager reactiveAuthenticationManager;
    private final JWTService jwtService;
    public Logging(ReactiveAuthenticationManager reactiveAuthenticationManager, JWTService jwtService){
        this.reactiveAuthenticationManager = reactiveAuthenticationManager;
        this.jwtService = jwtService;
    }
    @PostMapping("/userLogin")
    public Mono<String> userLogin(@RequestBody CustomUserDetailsDTO customUserDetailsDTO){
        String email = customUserDetailsDTO.getEmail();
        String password = customUserDetailsDTO.getPassword();
        System.out.println("========== LOGIN ENDPOINT REACHED ==========");
        System.out.println("Email: " + email);
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(
                email,
                password
        );
        return reactiveAuthenticationManager
                .authenticate(usernamePasswordAuthenticationToken)
                .map(authentication -> {
                    System.out.print(authentication);
//                    Now call the JWT Service for generating the token,
                    String role = authentication
                            .getAuthorities()
                            .stream()
                            .findFirst()
                            .map(authority -> authority.getAuthority())
                            .orElse("ROLE_USER");

                    String token = jwtService.generateToken(email,role);
                    return token;
                });
    }

    @PostMapping("/test")
    public Mono<String> test() {
        System.out.println("========== TEST ENDPOINT REACHED ==========");
        return Mono.just("Controller is working");
    }
    @PostMapping("/customerLogin")
    public Mono<String> customerLogin(@RequestBody CustomerCustomUserDetailsDTO customerCustomUserDetailsDTO){
        String email = customerCustomUserDetailsDTO.getEmail();
        String password = customerCustomUserDetailsDTO.getPassword();
        System.out.println("========== LOGIN ENDPOINT REACHED ==========");
        System.out.println("Email: " + email);
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(
                        email,
                        password
                );
        return reactiveAuthenticationManager
                .authenticate(usernamePasswordAuthenticationToken)
                .map(authentication -> {
                    System.out.print(authentication);
//                    Now call the JWT Service for generating the token,
                    String role = authentication
                            .getAuthorities()
                            .stream()
                            .findFirst()
                            .map(authority -> authority.getAuthority())
                            .orElse("ROLE_USER");

                    String token = jwtService.generateToken(email,role);
                    return token;
                });
    }
}
