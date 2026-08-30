package com.arun.AuthServer.Repository;

import com.arun.AuthServer.Users.TRAVCustomUserDetails;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CustomUserDetailsRepository extends ReactiveMongoRepository<TRAVCustomUserDetails,String> {
}
