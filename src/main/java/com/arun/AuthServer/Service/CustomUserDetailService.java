package com.arun.AuthServer.Service;

import com.arun.AuthServer.Repository.CustomUserDetailsRepository;
import com.arun.AuthServer.Repository.CustomerCustomUserDetailsRepository;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CustomUserDetailService implements ReactiveUserDetailsService {
    private final CustomUserDetailsRepository customUserDetailsRepository;
    private final CustomerCustomUserDetailsRepository customerCustomUserDetailsRepository;
    public CustomUserDetailService(CustomUserDetailsRepository customUserDetailsRepository, CustomerCustomUserDetailsRepository customerCustomUserDetailsRepository){
        this.customUserDetailsRepository = customUserDetailsRepository;
        this.customerCustomUserDetailsRepository = customerCustomUserDetailsRepository;
    }
    @Override
    public Mono<UserDetails> findByUsername(String username) throws UsernameNotFoundException {
        return
                customUserDetailsRepository
                        .findById(username)
                        .map(user -> (UserDetails) user)
                        .switchIfEmpty(
                                customerCustomUserDetailsRepository
                                        .findById(username)
                                        .map(customer -> (UserDetails)customer)
                        )
                        .switchIfEmpty(
                                Mono.error(
                                        new UsernameNotFoundException("User not found "+username)
                                )
                        );
    }
}
