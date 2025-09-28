package com.Exercise;

// 运行时异常继承RuntimeException，编译时异常继承Exception
public class NameFormatException extends RuntimeException {
    public NameFormatException() {
        super();
    }

    public NameFormatException(String message) {
        super(message);
    }
}
