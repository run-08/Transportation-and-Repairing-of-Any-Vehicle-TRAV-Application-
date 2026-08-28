package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "AuthUser")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TRAVAuthUser {
    @Id
    private String email;
    private String password;
    private String role;
}
