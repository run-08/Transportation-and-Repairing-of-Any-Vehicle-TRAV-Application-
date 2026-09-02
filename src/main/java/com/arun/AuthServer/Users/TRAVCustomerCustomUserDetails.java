package com.arun.AuthServer.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "AuthCustomer")
public class TRAVCustomerCustomUserDetails {
    @Id
    private String email;
    @Field(name = "role")
    private String role;
    @Field(name="password")
    private String password;
}
