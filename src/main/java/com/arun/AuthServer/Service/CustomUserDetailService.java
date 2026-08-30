package com.arun.AuthServer.Service;

import com.arun.AuthServer.Repository.CustomUserDetailsRepository;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CustomUserDetailService implements ReactiveUserDetailsService {
    private final CustomUserDetailsRepository customUserDetailsRepository;
    public CustomUserDetailService(CustomUserDetailsRepository customUserDetailsRepository){
        this.customUserDetailsRepository = customUserDetailsRepository;
    }
    @Override
    public Mono<UserDetails> findByUsername(String username) throws UsernameNotFoundException {
        return
                customUserDetailsRepository
                        .findById(username)
                        .cast(UserDetails.class);
    }
}
