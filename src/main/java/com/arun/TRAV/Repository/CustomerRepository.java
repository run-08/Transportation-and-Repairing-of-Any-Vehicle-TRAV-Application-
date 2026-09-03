package com.arun.TRAV.Repository;

import com.arun.TRAV.Users.Customer;
import com.arun.TRAV.Users.TRAVCustomer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CustomerRepository extends ReactiveMongoRepository<TRAVCustomer,String> {
}
