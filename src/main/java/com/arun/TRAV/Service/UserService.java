package com.arun.TRAV.Service;

import com.arun.TRAV.DTO.TRAVUserDTO;
import com.arun.TRAV.Exceptions.UserException;
import com.arun.TRAV.Exceptions.UserExistException;
import com.arun.TRAV.Exceptions.UserNotFoundException;
import com.arun.TRAV.Repository.UserRepository;
import com.arun.TRAV.Users.TRAVAuthUser;
import com.arun.TRAV.Users.TRAVUser;
import com.arun.TRAV.Users.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AuthUserService authUserService;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, AuthUserService authUserService,PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.authUserService = authUserService;
        this.passwordEncoder = passwordEncoder;
    }
    public Mono<User> createUser(Map<String,String> map) throws UserException {
            TRAVUser travUser = MapToEntity(map);
            setEncryptedPassword(travUser);
            TRAVAuthUser authUser = getAuthUserFromTRAVUser(travUser);
//            now set the password as null in travUser
        travUser.setPassword(null);
            int travUserId = travUser.getId();
            return
                    userRepository
                            .existsById(travUserId)
                            .flatMap( userExist -> {
                                if(userExist) {
                                    return Mono
                                            .error(
                                                    new UserExistException("User Already found! Please sign in")
                                            );
                                }
                                return
                                        authUserService.persistAuthUser(authUser)
                                                .flatMap(saved -> userRepository.save(travUser));

                            })
                            .map(this::EntityToDTO);

    }

    private  TRAVUser DTOToEntity(TRAVUserDTO travUserDTO){
        return
                TRAVUser
                        .builder()
                        .id(travUserDTO.getId())
                        .email(travUserDTO.getEmail())
                        .phoneNumber(travUserDTO.getPhoneNumber())
                        .age(travUserDTO.getAge())
                        .whatsappNumber(travUserDTO.getWhatsappNumber())
                        .maritalStatus(travUserDTO.getMaritalStatus())
                        .createdAt(travUserDTO.getCreatedAt())
                        .dateOfBirth(travUserDTO.getDateOfBirth())
                        .name(travUserDTO.getName())
                        .address(travUserDTO.getAddress())
                        .password(travUserDTO.getPassword())
                        .role("USER")
                        .build();
    }
    private User EntityToDTO(User travUser){
        return
                TRAVUserDTO
                        .builder()
                        .id(travUser.getId())
                        .name(travUser.getName())
                        .email(travUser.getEmail())
                        .address(travUser.getAddress())
                        .age(travUser.getAge())
                        .phoneNumber(travUser.getPhoneNumber())
                        .whatsappNumber(travUser.getWhatsappNumber())
                        .dateOfBirth(travUser.getDateOfBirth())
                        .maritalStatus(travUser.getMaritalStatus())
                        .createdAt(travUser.getCreatedAt())
                        .role("USER")
                        .build();
    }
    private TRAVUser MapToEntity(Map<String,String> map){
        Integer id = Integer.parseInt(map.get("id"));
        String name = map.get("name");
        String email = map.get("email");
        String address = map.get("address");
        String whatsappNumber = map.get("whatsappNumber");
        Integer age = Integer.parseInt(map.get("age"));
        String aadharNumber = map.get("aadharNumber");
        String phoneNumber = map.get("phoneNumber");
        String dateOfBirth = map.get("dateOfBirth");
        Boolean maritalStatus = Boolean.parseBoolean(map.get("maritalStatus"));
        String createdAt = map.get("createdAt");
        String TRAVCustomerId = map.get("TRAVCustomerId");
        String password = map.get("password");
        String role = "USER";
        return TRAVUser.builder()
                .id(id)
                .name(name)
                .whatsappNumber(whatsappNumber)
                .email(email)
                .phoneNumber(phoneNumber)
                .address(address)
                .age(age)
                .dateOfBirth(dateOfBirth)
                .maritalStatus(maritalStatus)
                .createdAt(createdAt)
                .password(password)
                .role(role)
                .build();
    }
    private TRAVAuthUser getAuthUserFromTRAVUser(TRAVUser travUser){
        return
                TRAVAuthUser
                .builder()
                        .email(travUser.getEmail())
                        .password(travUser.getPassword())
                        .role(travUser.getRole())
                          .build();
    }
    private void setEncryptedPassword(TRAVUser travUser){
        String password = travUser.getPassword();
        String encryptedPassword = passwordEncoder.encode(password);
        travUser.setPassword(encryptedPassword);
    }
    public Mono<User> updateUser(Map<String,String> updatedTRAVUserDetails){
        Integer travUserId = Integer.parseInt(updatedTRAVUserDetails.get("id"));
        return
                getTRAVUser(travUserId)
                        .flatMap(travUser ->  {
                            updatedTRAVUserDetails.forEach((key,value) -> {
                                if(!key.equals("id")){
                                    updatedTRAVUserDetails(key,value,travUser);
                                }
                            });
                            return userRepository.save(travUser);
                        })
                        .map(this::EntityToDTO);
    }
    private Mono<User> getTRAVUser(Integer id){
        return

                userRepository
                        .findById(id);
    }
    private void updatedTRAVUserDetails(String attributeName, String value, User travUser
    ){
        switch (attributeName) {
            case "name":
                travUser.setName(value);
                break;

            case "email":
                travUser.setEmail(value);
                break;

            case "address":
                travUser.setAddress(value);
                break;

            case "age":
                travUser.setAge(Integer.parseInt(value));
                break;

            case "phoneNumber":
                travUser.setPhoneNumber(value);
                break;

            case "whatsappNumber":
                travUser.setWhatsappNumber(value);
                break;

            case "dateOfBirth":
                travUser.setDateOfBirth(value);
                break;

            case "maritalStatus":
                travUser.setMaritalStatus(Boolean.parseBoolean(value));
                break;

            case "password":
                travUser.setPassword(value);
                break;
        }
    }
    public Mono<User> deleteUser(Integer id){
        return
                userRepository
                        .existsById(id)
                        .flatMap(exists -> {
                            if(!exists){
                                return Mono.error(
                                        new UserNotFoundException()
                                );
                            }
                            return getTRAVUser(id);
                        })
                        .flatMap( user ->
                            userRepository.deleteById(id).thenReturn(user)
                        )
                        .map(this::EntityToDTO);
    }
}
