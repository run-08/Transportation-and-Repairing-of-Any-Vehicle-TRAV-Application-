package com.arun.TRAV.DTO;

import com.arun.TRAV.Users.Customer;
import com.arun.TRAV.Users.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.stereotype.Component;

@Component
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class TRAVUserDTO extends User {

}
