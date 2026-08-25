package com.arun.TRAV.Endpoint;

import com.arun.TRAV.Exceptions.UserException;
import com.arun.TRAV.Users.TRAVUser;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController("/create")
public class UserAPI {

    @PostMapping("/user")
    public Mono<TRAVUser> createUser(@RequestBody Map<String,String> travUserDetails) throws UserException {
        try{
            TRAVUser travUser = new TRAVUser();

        }
        catch (Exception e){
            throw new UserException(e.getMessage());
        }
    }
}
