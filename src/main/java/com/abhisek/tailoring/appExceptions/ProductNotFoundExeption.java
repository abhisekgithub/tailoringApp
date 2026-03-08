package com.abhisek.tailoring.appExceptions;

public class ProductNotFoundExeption extends RuntimeException {
    public ProductNotFoundExeption(String productId) {
        super("Requested Product not found: "+ productId);
    }
}
