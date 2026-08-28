    package com.arun.TRAV.Endpoint;

    import com.arun.TRAV.Exceptions.CustomerException;
    import com.arun.TRAV.Exceptions.UserException;
    import com.arun.TRAV.Service.CreateCustomerService;
    import com.arun.TRAV.Service.CreateUserService;
    import com.arun.TRAV.Users.Customer;
    import com.arun.TRAV.Users.User;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;
    import reactor.core.publisher.Mono;

    import java.util.Map;

    @RestController
    @RequestMapping("create/")
    public class UserAPI {
        private final CreateUserService createUserService;
        private final CreateCustomerService createCustomerService;
        public UserAPI(CreateUserService createUserService,CreateCustomerService createCustomerService){
            this.createUserService = createUserService;
            this.createCustomerService = createCustomerService;
        }
        @PostMapping("/user")
        public Mono<User> createUser(@RequestBody Map<String,String> travUserDetails) throws UserException {
            try{
                return
                        createUserService
                                .createUser(travUserDetails);
            }
            catch (Exception e){
                throw new UserException(e.getMessage());
            }
        }
        @PostMapping("/TRAVCustomer")
        public Mono<Customer> createTRAVCustomer(@RequestBody Map<String,Object> travUserDetails) throws CustomerException {
            try{
                return
                        createCustomerService
                                .createCustomer(travUserDetails);
            }
            catch (Exception e){
                throw new CustomerException(e.getMessage());
            }

        }
    }
