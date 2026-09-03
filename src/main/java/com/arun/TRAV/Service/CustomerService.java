package com.arun.TRAV.Service;

import com.arun.TRAV.DTO.TRAVCustomerDTO;
import com.arun.TRAV.Exceptions.CustomerException;
import com.arun.TRAV.Exceptions.CustomerExistException;
import com.arun.TRAV.Exceptions.RegistrationNumberException;
import com.arun.TRAV.Exceptions.UserNotFoundException;
import com.arun.TRAV.Repository.AuthCustomerRepository;
import com.arun.TRAV.Repository.CustomerRepository;
import com.arun.TRAV.Repository.UserRepository;
import com.arun.TRAV.Users.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final AuthCustomerService authCustomerService;
    private final PasswordEncoder passwordEncoder;
    private final VehicleValidationService vehicleValidationService;
    public CustomerService(CustomerRepository customerRepository, UserRepository userRepository, AuthCustomerService authCustomerService, PasswordEncoder passwordEncoder, VehicleValidationService vehicleValidationService){
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
        this.authCustomerService = authCustomerService;
        this.passwordEncoder = passwordEncoder;
        this.vehicleValidationService = vehicleValidationService;
    }
    public Mono<Customer> createCustomer(Map<String,Object> map) throws UserNotFoundException, CustomerException, CustomerExistException, RegistrationNumberException {
        TRAVCustomer travCustomer = MapToEntity(map);
        String travCustomerId = travCustomer.getTravCustomerId();
        TRAVAuthCustomer travAuthCustomer = getTravAuthCustomer(travCustomer);
//        now set the travCustomer password as null,
        travCustomer.setPassword(null);
        return
                customerRepository
                        .existsById(travCustomerId)
                        .flatMap(isExist -> {
                            if(isExist){
                                return
                                        Mono
                                                .error(
                                                        new CustomerException("Customer with ID: "+(travCustomerId)+" already exists")
                                                );
                            }
                            return
                                    authCustomerService
                                            .persistAuthCustomer(travAuthCustomer)
                                            .flatMap( saved -> customerRepository.save(travCustomer));

                        });

    }
    private TRAVCustomer MapToEntity(Map<String,Object> travCustomerDetails) throws CustomerException, RegistrationNumberException {
        String id = travCustomerDetails.get("travCustomerId").toString();
        if (id == null || id.isBlank() || id.isEmpty()) {
            throw new CustomerException(id + " invalid!");
        }
        List<List<String>> listOfVehiclesDatas = (List<List<String>>) travCustomerDetails.get("vehicles");
        if (listOfVehiclesDatas == null || listOfVehiclesDatas.isEmpty()) {
            throw new CustomerException("Vehicles is not to be Empty!");
        }
        List<Vehicle> listOfVehicles = new ArrayList<>();
        for(List<String> vehicleDetails: listOfVehiclesDatas){
            if(vehicleDetails == null || vehicleDetails.isEmpty()){
                throw new CustomerException("Vehicles is not to be Empty!");
            }
            listOfVehicles.add(getFormattedVehicles(vehicleDetails));
        }
        validateVehicle(listOfVehicles);
        String password = travCustomerDetails.get("password").toString();
        Integer age = Integer.parseInt(travCustomerDetails.get("age").toString());
        String aadhaarNumber = travCustomerDetails.get("aadhaarNumber").toString();
        String role = travCustomerDetails.get("role").toString();
        String location = travCustomerDetails.get("location").toString();
        String experience = travCustomerDetails.get("experience").toString();
        String name = travCustomerDetails.get("name").toString();
        String email = travCustomerDetails.get("email").toString();
        return TRAVCustomer
                .builder()
                .travCustomerId(id)
                .vehicles(listOfVehicles)
                .password(password)
                .location(location)
                .experience(experience)
                .role(role)
                .age(age)
                .email(email)
                .name(name)
                .build();
    }
    private boolean validateVehicle(List<Vehicle> vehicleList)  {
        for(Vehicle vehicle : vehicleList){
            try {
                String registrationNumber = vehicle.getRegistrationNumber();
                String insuranceNumber = vehicle.getInsuranceNumber();
                String rcDocumentNumber = vehicle.getRcDocumentNumber();
                String licenseNumber = vehicle.getLicenseNumber();
                vehicleValidationService.validateRegistrationNumber(registrationNumber);
                vehicleValidationService.validateInsuranceNumber(insuranceNumber);
                vehicleValidationService.validateRcDocumentNumber(rcDocumentNumber);
                vehicleValidationService.validateLicenseNumber(licenseNumber);
            }
            catch (Exception e){
                throw new RuntimeException(e.getMessage());
            }

        }
        return true;
    }
    private Customer EntityTODTO(Customer travCustomer){
        return
                TRAVCustomerDTO
                        .builder()
                        .name(travCustomer.getName())
                        .travCustomerId(travCustomer.getTravCustomerId())
                        .vehicles(travCustomer.getVehicles())
                        .role(travCustomer.getRole())
                        .age(travCustomer.getAge())
                        .experience(travCustomer.getExperience())
                        .location(travCustomer.getLocation())
                        .name(travCustomer.getName())
                        .email(travCustomer.getEmail())
                        .build();
    }
    private Customer DTOToEntity(TRAVCustomerDTO travCustomerDTO){
        return
                TRAVCustomer
                        .builder()
                        .travCustomerId(travCustomerDTO.getTravCustomerId())
                        .vehicles(travCustomerDTO.getVehicles())
                        .role(travCustomerDTO.getRole())
                        .location(travCustomerDTO.getLocation())
                        .age(travCustomerDTO.getAge())
                        .role(travCustomerDTO.getRole())
                        .experience(travCustomerDTO.getExperience())
                        .name(travCustomerDTO.getName())
                        .email(travCustomerDTO.getEmail())
                        .build();
    }
    private TRAVAuthCustomer getTravAuthCustomer(Customer travAuthCustomer){
        String password = travAuthCustomer.getPassword();
        String encryptedPassword = passwordEncoder.encode(password);
        return 
                TRAVAuthCustomer
                        .builder()
                        .email(travAuthCustomer.getEmail())
                        .password(encryptedPassword)
                        .role(travAuthCustomer.getRole())
                        .build();
    }
    public Mono<Customer> updateTravCustomer(List<Vehicle> travCustomerVehicles, String travCustomerId,Map<String,String> travCustomerUserDetails){
        try{
            return
                    customerRepository
                            .findById(travCustomerId)
                            .map( travCustomer -> {
                                travCustomer.setVehicles(travCustomerVehicles);
                               return travCustomer;
                            })
                            .flatMap( travCustomer -> {
                                travCustomerUserDetails.forEach((key,value) -> {
                                    updateTravCustomerDetails(key,value,travCustomer);
                                });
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
    private void updateTravCustomerDetails(String attributeName, String value, Customer customer){
        switch (attributeName){
            case "name":
                customer.setName(value);
                break;
            case "email":
                customer.setEmail(value);
                break;
            case "age":
                customer.setAge(Integer.parseInt(value));
                break;
            case "location":
                customer.setLocation(value);
                break;
            case "experience":
                customer.setExperience(value);
                break;
        }
    }
    public Mono<Customer> deleteTravCustomer(String id){
        return
                customerRepository
                        .findById(id)
                        .flatMap( customer -> authCustomerService
                                .dropAuthCustomer(customer.getEmail())
                                .flatMap(isDropped -> customerRepository
                                       .deleteById(id)
                                        .thenReturn(customer)))
                        .map(this::EntityTODTO);
    }
    private Vehicle getFormattedVehicles(List<String> vehicleData){
        int idx = 0;
        return
                Vehicle
                        .builder()
                        .carName(vehicleData.get(idx++))
                        .carModel(vehicleData.get(idx++))
                        .carBrand(vehicleData.get(idx++))
                        .purchasedAt(vehicleData.get(idx++))
                        .registrationNumber(vehicleData.get(idx++))
                        .fuelType(vehicleData.get(idx++))
                        .insuranceNumber(vehicleData.get(idx++))
                        .rcDocumentNumber(vehicleData.get(idx++))
                        .licenseNumber(vehicleData.get(idx++))
                        .vehicleVerificationStatus(VehicleVerificationStatus.NOT_VERIFIED)
                        .build();
    }
}