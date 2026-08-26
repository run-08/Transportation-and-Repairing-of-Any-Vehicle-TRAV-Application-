package com.arun.TRAV.Service;

import com.arun.TRAV.DTO.TRAVCustomerDTO;
import com.arun.TRAV.Exceptions.CustomerException;
import com.arun.TRAV.Exceptions.CustomerExistException;
import com.arun.TRAV.Exceptions.UserNotFoundException;
import com.arun.TRAV.Repository.CustomerRepository;
import com.arun.TRAV.Users.Customer;
import com.arun.TRAV.Users.TRAVCustomer;
import com.arun.TRAV.Users.Vehicle;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class CreateCustomerService {
    private final CustomerRepository customerRepository;
    private final CreateUserService createUserService;
    public CreateCustomerService(CustomerRepository customerRepository, CreateUserService createUserService){
        this.customerRepository = customerRepository;
        this.createUserService = createUserService;
    }
    public Mono<Customer> createCustomer(Map<String,Object> map) throws UserNotFoundException, CustomerException, CustomerExistException {
        int travUserId = Integer.parseInt(map.get("travUserId").toString());
        if(!createUserService.isUserExist(travUserId)){
            throw new UserNotFoundException();
        }
        Customer travCustomer = MapToEntity(map);
        String travCustomerId = travCustomer.getTravCustomerId();
        if(isCustomerExist(travCustomerId)){
            throw new CustomerExistException(travCustomerId+" already exists! Please sign in");
        }
        travCustomer = customerRepository.save(travCustomer);
        return Mono.just(EntityTODTO(travCustomer));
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
    public Boolean isCustomerExist(String travCustomerId){
        return customerRepository.existsById(travCustomerId);
    }
    private Customer EntityTODTO(Customer travCustomer){
        return
                TRAVCustomerDTO
                        .builder()
                        .travCustomerId(travCustomer.getTravCustomerId())
                        .vehicles(travCustomer.getVehicles())
                        .build();
    }
    private Customer DTOToEntity(TRAVCustomerDTO travCustomerDTO){
        return
                TRAVCustomer
                        .builder()
                        .travCustomerId(travCustomerDTO.getTravCustomerId())
                        .vehicles(travCustomerDTO.getVehicles())
                        .build();
    }
}