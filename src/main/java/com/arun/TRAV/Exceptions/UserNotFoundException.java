package com.arun.TRAV.Exceptions;

public class UserNotFoundException extends Exception{
    public UserNotFoundException(){
        super("TRAV User need to be created!");
    }
}
