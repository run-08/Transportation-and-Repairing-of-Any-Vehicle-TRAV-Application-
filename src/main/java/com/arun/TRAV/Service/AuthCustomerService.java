package com.arun.TRAV.Service;

import com.arun.TRAV.Exceptions.AuthCustomerException;
import com.arun.TRAV.Repository.AuthCustomerRepository;
import com.arun.TRAV.Users.TRAVAuthCustomer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthCustomerService {
    private final AuthCustomerRepository authCustomerRepository;
    public Mono<Boolean> persistAuthCustomer(TRAVAuthCustomer travAuthCustomer){
        try{
            return
                    authCustomerRepository
                            .save(travAuthCustomer)
                            .map(saved -> true);
        }
        catch (Exception e){
            return Mono
                    .error(new AuthCustomerException(e.getMessage()));
        }
    }
}
