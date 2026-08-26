package com.arun.TRAV.Service;

import com.arun.TRAV.DTO.TRAVUserDTO;
import com.arun.TRAV.Exceptions.UserException;
import com.arun.TRAV.Exceptions.UserExistException;
import com.arun.TRAV.Repository.UserRepository;
import com.arun.TRAV.Users.TRAVUser;
import com.arun.TRAV.Users.User;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class CreateUserService {
    private final UserRepository userRepository;
    public CreateUserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public Mono<User> createUser(Map<String,String> map) throws UserException {
            TRAVUser travUser = MapToEntity(map);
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
                                return userRepository.save(travUser);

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
                .createdAt(createdAt)
                .TRAVCustomerId(TRAVCustomerId)
                .createdAt(createdAt)
                .build();
    }

}
