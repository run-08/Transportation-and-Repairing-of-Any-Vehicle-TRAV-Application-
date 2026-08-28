package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Document
public abstract class User {
    @Id
    protected Integer id;
    @Field(name = "name")
    protected String name;
    @Field(name = "email")
    protected String email;
    @Field(name = "address")
    protected String address;
    @Field(name = "age")
    protected Integer age;
    @Field(name = "aadharNumber")
    protected String aadharNumber;
    @Field(name = "phoneNumber")
    protected String phoneNumber;
    @Field(name = "whatsappNumber")
    protected String whatsappNumber;
    @Field(name = "dateOfBirth")
    protected String dateOfBirth;
    @Field(name = "maritalStatus")
    protected Boolean maritalStatus;
    @Field(name = "createdAt")
    protected String createdAt;
    @Field(name = "TRAVCustomerId")
    protected String TRAVCustomerId;
    @Field(name="password")
    protected String password;
    @Field(name="role")
    protected String role;
}
