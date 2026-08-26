package com.arun.TRAV.Repository;

import com.arun.TRAV.Users.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
public interface CustomerRepository extends MongoRepository<Customer,String> {
}
