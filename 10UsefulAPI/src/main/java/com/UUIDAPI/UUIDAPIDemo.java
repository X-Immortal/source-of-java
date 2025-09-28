package com.UUIDAPI;

import java.util.UUID;

public class UUIDAPIDemo {
    public static void main(String[] args) {
        System.out.println(UUID.randomUUID().toString().replace("-", ""));
    }
}
