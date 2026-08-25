package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TRAVCustomer {
    private String travCustomerId;
    private List<Vehicle> vehicles;
}
