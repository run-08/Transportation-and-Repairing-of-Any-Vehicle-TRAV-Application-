package com.arun.TRAV.Service;

import com.arun.TRAV.DTO.TRAVCustomerDTO;
import com.arun.TRAV.Exceptions.CustomerException;
import com.arun.TRAV.Exceptions.CustomerExistException;
import com.arun.TRAV.Exceptions.UserNotFoundException;
import com.arun.TRAV.Repository.CustomerRepository;
import com.arun.TRAV.Repository.UserRepository;
import com.arun.TRAV.Users.Customer;
import com.arun.TRAV.Users.TRAVCustomer;
import com.arun.TRAV.Users.Vehicle;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    public CustomerService(CustomerRepository customerRepository, UserRepository userRepository){
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
    }
    public Mono<Customer> createCustomer(Map<String,Object> map) throws UserNotFoundException, CustomerException, CustomerExistException {
        Customer travCustomer = MapToEntity(map);
        int travUserId = Integer.parseInt(map.get("travUserId").toString());
        String travCustomerId = travCustomer.getTravCustomerId();
        return userRepository
                .existsById(travUserId)
                .flatMap( userExist -> {
                    if(!userExist){
                        return Mono
                                .error( new UserNotFoundException());
                    };
                    return customerRepository
                            .existsById(travCustomerId)
                            .flatMap( customerExist -> {
                                if(customerExist) {
                                     return Mono
                                            .error(
                                                    new CustomerExistException(travCustomerId + " already registered! Please sign in")
                                            );
                                }
                                return customerRepository.save(travCustomer);

                            }).map(this::EntityTODTO);
                });

    }
    private TRAVCustomer MapToEntity(Map<String,Object> travCustomerDetails) throws CustomerException {
        String id = travCustomerDetails.get("travCustomerId").toString();
        if (id == null || id.isBlank() || id.isEmpty()) {
            throw new CustomerException(id + " invalid!");
        }
        List<Vehicle> listOfVehicles = (List<Vehicle>) travCustomerDetails.get("vehicles");
        if (listOfVehicles == null || listOfVehicles.isEmpty()) {
            throw new CustomerException("Vehicles is not to be Empty!");
        }
        return TRAVCustomer
                .builder()
                .travCustomerId(id)
                .vehicles(listOfVehicles)
                .build();
    }
    private Customer EntityTODTO(Customer travCustomer){
        return
                TRAVCustomerDTO
                        .builder()
                        .travCustomerId(travCustomer.getTravCustomerId())
                        .vehicles(travCustomer.getVehicles())
                        .role(travCustomer.getRole())
                        .build();
    }
    private Customer DTOToEntity(TRAVCustomerDTO travCustomerDTO){
        return
                TRAVCustomer
                        .builder()
                        .travCustomerId(travCustomerDTO.getTravCustomerId())
                        .vehicles(travCustomerDTO.getVehicles())
                        .role(travCustomerDTO.getRole())
                        .build();
    }
    public Mono<Customer> updateTravCustomer(List<Vehicle> travCustomerVehicles, String travCustomerId){
        try{
            return
                    customerRepository
                            .findById(travCustomerId)
                            .flatMap( travCustomer -> {
                                travCustomer.setVehicles(travCustomerVehicles);
                                return customerRepository.save(travCustomer);
                            })
                            .map(this::EntityTODTO);
        }
        catch (Exception e){
            return Mono.error(
                    new CustomerException(e.getMessage())
            );
        }
    }
    public Mono<Customer> deleteTravCustomer(String id){
        return
                customerRepository
                        .findById(id)
                        .flatMap( customer -> {
                            return customerRepository
                                    .deleteById(id)
                                    .thenReturn(customer);
                        })
                        .map(this::EntityTODTO);
    }
}