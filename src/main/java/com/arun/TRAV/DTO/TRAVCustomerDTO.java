package com.arun.TRAV.DTO;

import com.arun.TRAV.Users.Customer;
import com.arun.TRAV.Users.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.stereotype.Component;

@SuperBuilder
@Data
public class TRAVCustomerDTO extends Customer {
}
