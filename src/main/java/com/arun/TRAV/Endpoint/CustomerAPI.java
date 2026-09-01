package com.arun.TRAV.Endpoint;

import com.arun.TRAV.Exceptions.CustomerException;
import com.arun.TRAV.Service.CustomerService;
import com.arun.TRAV.Users.Customer;
import com.arun.TRAV.Users.Vehicle;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerAPI {
    private final CustomerService customerService;
    @GetMapping("/demo")
    public Mono<String> test(){
        return
                Mono
                        .just("<h1>Thank You for being TRAV Customer</h1>");
    }
    @PostMapping("/TRAVCustomer")
    public Mono<Customer> createTRAVCustomer(@RequestBody Map<String,Object> travUserDetails) throws CustomerException {
        try{
            return
                    customerService
                            .createCustomer(travUserDetails);
        }
        catch (Exception e){
            throw new CustomerException(e.getMessage());
        }
    }
    @PutMapping("/update")
    public Mono<Customer> updateCustomer(List<Vehicle> travCustomerVehicles,String travCustomerId) throws CustomerException {
        try{
            return
                    customerService
                            .updateTravCustomer(travCustomerVehicles,travCustomerId);
        }
        catch (Exception e){
            throw new CustomerException(e.getMessage());
        }
    }
    @DeleteMapping("/delete")
    public Mono<Customer> deleteCustomer(String id) throws CustomerException {
        try{
            return
                    customerService
                            .deleteTravCustomer(id);
        }
        catch (Exception e){
            throw new CustomerException(e.getMessage());
        }
    }
}
