package com.arun.TRAV.Service;

import com.arun.TRAV.DTO.TRAVUserDTO;
import com.arun.TRAV.Exceptions.UserException;
import com.arun.TRAV.Exceptions.UserExistException;
import com.arun.TRAV.Repository.UserRepository;
import com.arun.TRAV.Users.TRAVAuthUser;
import com.arun.TRAV.Users.TRAVUser;
import com.arun.TRAV.Users.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class CreateUserService {
    private final UserRepository userRepository;
    private final AuthUserService authUserService;
    private final PasswordEncoder passwordEncoder;
    public CreateUserService(UserRepository userRepository, AuthUserService authUserService,PasswordEncoder passwordEncoder){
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
                            .map(this::EntityToDTO)
                            .onErrorMap(e -> {
                                if(e instanceof UserExistException){
                                    return e;
                                }
                                return new UserException(e.getMessage());
                            });

    }

    private  TRAVUser DTOToEntity(TRAVUserDTO travUserDTO){
        return
                TRAVUser
                        .builder()
                        .id(travUserDTO.getId())
                        .email(travUserDTO.getEmail())
                        .phoneNumber(travUserDTO.getPhoneNumber())
                        .age(travUserDTO.getAge())
                        .aadharNumber(travUserDTO.getAadharNumber())
                        .whatsappNumber(travUserDTO.getWhatsappNumber())
                        .maritalStatus(travUserDTO.getMaritalStatus())
                        .createdAt(travUserDTO.getCreatedAt())
                        .TRAVCustomerId(travUserDTO.getTRAVCustomerId())
                        .dateOfBirth(travUserDTO.getDateOfBirth())
                        .name(travUserDTO.getName())
                        .address(travUserDTO.getAddress())
                        .password(travUserDTO.getPassword())
                        .role("USER")
                        .build();
    }
    private User EntityToDTO(TRAVUser travUser){
        return
                TRAVUserDTO
                        .builder()
                        .id(travUser.getId())
                        .name(travUser.getName())
                        .email(travUser.getEmail())
                        .address(travUser.getAddress())
                        .age(travUser.getAge())
                        .aadharNumber(travUser.getAadharNumber())
                        .phoneNumber(travUser.getPhoneNumber())
                        .whatsappNumber(travUser.getWhatsappNumber())
                        .dateOfBirth(travUser.getDateOfBirth())
                        .maritalStatus(travUser.getMaritalStatus())
                        .createdAt(travUser.getCreatedAt())
                        .TRAVCustomerId(travUser.getTRAVCustomerId())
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
                .aadharNumber(aadharNumber)
                .address(address)
                .age(age)
                .dateOfBirth(dateOfBirth)
                .maritalStatus(maritalStatus)
                .TRAVCustomerId(TRAVCustomerId)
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

}
