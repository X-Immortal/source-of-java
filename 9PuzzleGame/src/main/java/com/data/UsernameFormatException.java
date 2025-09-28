package com.data;

import java.io.Serial;

public class UsernameFormatException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 8037195726021744380L;

    public UsernameFormatException(String message) {
        super(message);
    }

    public UsernameFormatException() {
        super();
    }
}
