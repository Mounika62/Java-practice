package com.lld.coffeemachine.exceptions;

public class OutOfStockException extends RuntimeException {

    public OutOfStockException (String message) {
        super(message);
    }
}
