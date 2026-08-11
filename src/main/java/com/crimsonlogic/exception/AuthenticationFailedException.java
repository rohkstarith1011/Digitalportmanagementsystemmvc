package com.crimsonlogic.exception;

public class AuthenticationFailedException extends Exception{
    public AuthenticationFailedException(String message) {
        super(message);
    }
}
