package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Document(collection = "customer")
public abstract class Customer {
    @Id
    protected String travCustomerId;
    @Field(name="vehicles")
    protected List<Vehicle> vehicles;
    protected String role;
    @Field(name="name")
    protected String name;
    @Field(name="email")
    protected String email;
    @Field(name="age")
    protected Integer age;
    @Field(name="location")
    protected  String location;
    @Field(name="experience")
    protected String experience;
    @Field(name="aadhaarNumber")
    protected String aadhaarNumber;
    @Field(name="password")
    protected String password;

}
