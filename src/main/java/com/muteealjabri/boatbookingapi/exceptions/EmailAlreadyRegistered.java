package com.muteealjabri.boatbookingapi.exceptions;

public class EmailAlreadyRegistered extends RuntimeException{

    public EmailAlreadyRegistered(String message) {
        super(message);
    }
}
