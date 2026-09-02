package com.arun.TRAV.Repository;

import com.arun.TRAV.Users.TRAVAuthCustomer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthCustomerRepository extends ReactiveMongoRepository<TRAVAuthCustomer,String> {
}
