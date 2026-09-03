 package com.arun.TRAV.Endpoint;

    import com.arun.TRAV.Exceptions.UserException;
    import com.arun.TRAV.Service.UserService;
    import com.arun.TRAV.Users.User;
    import lombok.extern.slf4j.Slf4j;
    import org.springframework.web.bind.annotation.*;
    import reactor.core.publisher.Mono;
    import java.util.Map;

    @Slf4j
    @RestController
    @RequestMapping("user/")
    public class UserAPI {
        private final UserService userService;
        public UserAPI(UserService userService){
            this.userService = userService;
        }
        @GetMapping("/demo")
        public Mono<String> demo(){
            return Mono.just("This is demo");
        }
        @PostMapping("create")
        public Mono<User> createUser(@RequestBody Map<String,String> travUserDetails) throws UserException {
            log.info("User creating request gotten {}",travUserDetails);
            try{
                return
                        userService
                                .createUser(travUserDetails);
            }
            catch (Exception e){
                throw new UserException(e.getMessage());
            }
        }
        @PutMapping("/update")
        public Mono<User> updateUser(Map<String,String> travUserDetails) throws UserException {
            try{
                return
                        userService
                                .updateUser(travUserDetails);
            }
            catch (Exception e){
                throw new UserException(e.getMessage());
            }
        }
        @DeleteMapping("/delete")
        public Mono<User> deleteUser(@RequestBody Map<String,Integer> idDetails) throws UserException {
            log.info("User delete request has gotten at Endpoint!");
            try{
                Integer id = idDetails.get("id");
                return
                        userService
                                .deleteUser(id);
            }
            catch (Exception e){
                throw new UserException(e.getMessage());
            }
        }
    }
