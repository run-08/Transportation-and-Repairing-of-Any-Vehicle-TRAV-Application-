package com.arun.AuthServer.Repository;

import com.arun.AuthServer.Users.TRAVCustomerCustomUserDetails;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerCustomUserDetailsRepository extends ReactiveMongoRepository<TRAVCustomerCustomUserDetails,String> {
}
