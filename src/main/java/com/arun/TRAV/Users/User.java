package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public abstract class User {
    protected Integer id;
    protected String name;
    protected String email;
    protected String address;
    protected Integer age;
    protected String aadharNumber;
    protected String phoneNumber;
    protected String whatsappNumber;
    protected String dateOfBirth;
    protected Boolean maritalStatus;
    protected String createdAt;
    protected String TRAVCustomerId;
}
