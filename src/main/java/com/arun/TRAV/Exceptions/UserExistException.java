package com.arun.TRAV.Exceptions;
public class UserExistException extends Exception{
    public UserExistException(String errorMessage){
        super(errorMessage);
    }
}