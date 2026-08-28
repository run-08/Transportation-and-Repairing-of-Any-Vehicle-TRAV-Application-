package com.arun.TRAV.Service;

import com.arun.TRAV.Exceptions.AuthUserAlreadyExistException;
import com.arun.TRAV.Repository.AuthUserRepository;
import com.arun.TRAV.Users.TRAVAuthUser;
import com.arun.TRAV.Users.TRAVUser;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AuthUserService {
    private final AuthUserRepository authUserRepository;
    public AuthUserService(AuthUserRepository authUserRepository){
        this.authUserRepository = authUserRepository;
    }
    public Mono<Boolean> persistAuthUser(TRAVAuthUser authUser){
        return
                authUserRepository.existsById(authUser.getEmail()).flatMap( exist -> {
                   if(exist){
                       return Mono.error(new AuthUserAlreadyExistException(authUser.getEmail()+" already exists! Please sign in"));
                   }
                   return authUserRepository.save(authUser).map(saved -> true);
                });
    }
}
