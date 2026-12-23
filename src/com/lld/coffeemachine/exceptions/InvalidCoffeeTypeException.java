package com.lld.coffeemachine.exceptions;

public class InvalidCoffeeTypeException extends RuntimeException {

    public InvalidCoffeeTypeException (String message) {
        super(message);
    }
}
