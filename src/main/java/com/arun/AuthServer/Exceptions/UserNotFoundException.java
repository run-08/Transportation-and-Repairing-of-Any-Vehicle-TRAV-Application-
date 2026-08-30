package com.arun.AuthServer.Exceptions;

public class UserNotFoundException extends Exception{
    public UserNotFoundException(String email){
        super(email+" not registered! register first");
    }
}
