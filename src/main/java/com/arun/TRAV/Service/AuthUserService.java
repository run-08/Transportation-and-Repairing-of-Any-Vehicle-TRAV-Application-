package com.arun.TRAV.Service;

import com.arun.TRAV.Exceptions.AuthUserAlreadyExistException;
import com.arun.TRAV.Exceptions.TRAVAuthUserNotFoundException;
import com.arun.TRAV.Repository.AuthUserRepository;
import com.arun.TRAV.Users.TRAVAuthUser;
import com.arun.TRAV.Users.TRAVUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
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
    public Mono<Boolean> dropUser(String email){
        log.info("User Delete Request gotten at AuthService");
        try{
            return
                    authUserRepository
                            .existsById(email)
                            .flatMap( exist -> {
                                if(!exist){
                                    try {
                                        throw new TRAVAuthUserNotFoundException(email+" not founded!");
                                    } catch (TRAVAuthUserNotFoundException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                                return
                                        authUserRepository
                                                .findById(email);
                            })
                            .flatMap( travAuthUser -> authUserRepository.deleteById(email).thenReturn(true));

        }
        catch (Exception e){
            return
                    Mono
                            .error(
                                    new TRAVAuthUserNotFoundException(e.getMessage())
                            );
        }
    }
}
