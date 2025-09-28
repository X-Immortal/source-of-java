package com.data;

public class EmptyGameDataException extends RuntimeException {
    public EmptyGameDataException(String message) {
        super(message);
    }

    public EmptyGameDataException() {
        super();
    }
}
