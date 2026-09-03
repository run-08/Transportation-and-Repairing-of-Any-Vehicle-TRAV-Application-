package com.arun.TRAV.Users;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {
    private String carName;
    private String carModel;
    private String carBrand;
    private String purchasedAt;
    private String registrationNumber;
    private String fuelType;
    private String insuranceNumber;
    private String rcDocumentNumber;
    private String verificationStatus;
    private String licenseNumber;
    private VehicleVerificationStatus vehicleVerificationStatus;
}
