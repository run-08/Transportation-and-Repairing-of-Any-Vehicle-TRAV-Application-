package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TRAVCustomer extends Customer {

}
