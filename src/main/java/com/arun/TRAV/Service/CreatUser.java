package com.arun.TRAV.Service;

import com.arun.TRAV.DTO.TRAVUserDTO;
import com.arun.TRAV.Exceptions.UserException;
import com.arun.TRAV.Users.TRAVUser;
import com.arun.TRAV.Users.User;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class CreatUser {
    public Mono<User> createUser(Map<String,String> map) throws UserException {
        try{
            TRAVUser travUser = MapToEntity(map);
            return Mono.just(travUser);
        }
        catch (Exception e){
            throw new UserException(e.getMessage());
        }
    }
    public TRAVUser DTOToEntity(TRAVUserDTO travUserDTO){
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
    public TRAVUserDTO EntityToDTO(TRAVUser travUser){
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
    public TRAVUser MapToEntity(Map<String,String> map){
        Integer id = Integer.parseInt(map.get("id"));
        String name = map.get("name");
        String email = map.get("email");
        String address = map.get("address");
        String whatsappNumber = map.get("whatsappNumber");
        Integer age = Integer.parseInt(map.get("age"));
        String aadharNumber = map.get("aadharNumber");
        String phoneNumber = map.get("phoneNumber");
        String dateOfBirth = map.get("dateOfBirth");
        Boolean maritalStatus = Boolean.parseBoolean("maritalStatus");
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
