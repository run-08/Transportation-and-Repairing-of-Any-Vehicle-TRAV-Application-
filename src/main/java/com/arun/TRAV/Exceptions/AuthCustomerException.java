package com.arun.TRAV.Exceptions;

import com.arun.TRAV.Service.AuthCustomerService;

public class AuthCustomerException extends Exception{
    public AuthCustomerException(String errorMessage){
        super(errorMessage);
    }
}
