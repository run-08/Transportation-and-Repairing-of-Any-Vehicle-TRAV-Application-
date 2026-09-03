package com.arun.TRAV.Exceptions;

public class TRAVCustomerNotFoundException extends Exception{
    public TRAVCustomerNotFoundException(String errorMessage){
        super(errorMessage);
    }
}
