package com.arun.TRAV.Exceptions;

public class AuthUserAlreadyExistException extends Exception{
    public AuthUserAlreadyExistException(String errorMessage){
        super(errorMessage);
    }
}
