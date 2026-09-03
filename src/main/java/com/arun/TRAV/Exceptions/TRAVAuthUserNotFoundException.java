package com.arun.TRAV.Exceptions;

public class TRAVAuthUserNotFoundException extends Exception{
    public TRAVAuthUserNotFoundException(String errorMessage){
        super(errorMessage);
    }
}
