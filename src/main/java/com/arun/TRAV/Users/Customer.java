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
@Document
public abstract class Customer {
    @Id
    protected String travCustomerId;
    @Field(name="vehicles")
    protected List<Vehicle> vehicles;
    @Id
    protected String role;
}
