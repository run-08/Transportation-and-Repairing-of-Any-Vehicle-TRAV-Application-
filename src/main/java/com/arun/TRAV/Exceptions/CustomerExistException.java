package com.arun.TRAV.Exceptions;

public class CustomerExistException extends Exception{
    public CustomerExistException(String errorMessage){
        super(errorMessage);
    }
}
