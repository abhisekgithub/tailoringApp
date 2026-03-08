package com.abhisek.tailoring.appExceptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String productId) {
        super("Requested User not found: "+ productId);
    }
}
