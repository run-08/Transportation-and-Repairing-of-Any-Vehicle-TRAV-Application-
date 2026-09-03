package com.arun.TRAV.Service;

import com.arun.TRAV.Exceptions.InsuranceNumberException;
import com.arun.TRAV.Exceptions.LicenseNumberException;
import com.arun.TRAV.Exceptions.RegistrationNumberException;
import com.arun.TRAV.Exceptions.rcDocumentNumberException;
import reactor.core.publisher.Mono;

import java.util.Locale;
import java.util.regex.Pattern;

public class VehicleValidationService {
    private static final Pattern REGISTRATION_PATTERN = Pattern.compile("^[A-Z]{2}[0-9]{1,2}[A-Z]{1,3}[0-9]{1,4}$");
    private static final Pattern LICENSE_PATTERN =  Pattern.compile("^[A-Z0-9-]{5,20}$");
    public Mono<Boolean> validateRegistrationNumber(String registrationNumber) throws RegistrationNumberException {
        try{
            if(registrationNumber == null || registrationNumber.isEmpty()){
                return Mono.error(
                        new RegistrationNumberException(
                                "Registration number cannot be empty!"
                        )
                );
            }
            boolean isValidRegistrationNumber = isValidRegistrationNumber(registrationNumber);
            if(!isValidRegistrationNumber){
                throw new RegistrationNumberException(registrationNumber+" is not valid!");
            }
            return Mono
                    .just(true);
        }
        catch (Exception e){
            throw new RegistrationNumberException(e.getMessage());
        }
    }
    private  boolean isValidRegistrationNumber(String registrationNumber) throws RegistrationNumberException {
        registrationNumber = registrationNumber.replaceAll("\\s+","")
                .toUpperCase();
        return
                REGISTRATION_PATTERN.matcher(registrationNumber).matches();
    }
    public Mono<Boolean> validateInsuranceNumber(String insuranceNumber) throws InsuranceNumberException {
        try{
            if(insuranceNumber == null || insuranceNumber.isEmpty() || insuranceNumber.isBlank()){
                return
                        Mono
                                .error(
                                        new InsuranceNumberException("insuranceNumber is missing!")
                                );
            }
            return
                    Mono
                            .just(true);
        }
        catch (Exception e){
            throw new InsuranceNumberException(e.getMessage());
        }
    }
    public Mono<Boolean> validateRcDocumentNumber(String rcDocumentNumber) throws rcDocumentNumberException {
        try{
            if(rcDocumentNumber == null || rcDocumentNumber.isBlank() || rcDocumentNumber.isEmpty()){
                return
                        Mono
                                .error(
                                        new rcDocumentNumberException("rcDocumentNumber is missing!")
                                );
            }
            return
                    Mono
                            .just(true);
        }
        catch (Exception e){
            throw new rcDocumentNumberException(e.getMessage());
        }
    }
    public Mono<Boolean> validateLicenseNumber(String licenseNumber) throws LicenseNumberException {
        try{
            if(licenseNumber == null || licenseNumber.isEmpty() || licenseNumber.isBlank()){
                return
                        Mono
                                .error(
                                        new LicenseNumberException("licenseNumber is missing")
                                );
            }
            boolean isValidLicenseNumber = isValidLicenseNumber(licenseNumber);
            if(!isValidLicenseNumber){
                throw new LicenseNumberException(licenseNumber+" is missing!");
            }
            return Mono
                    .just(true);
        }
        catch (Exception e){
            throw new LicenseNumberException(e.getMessage());
        }
    }

    private boolean isValidLicenseNumber(String licenseNumber) {
        return LICENSE_PATTERN.matcher(licenseNumber).matches();
    }
}
