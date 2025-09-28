package com.MethodReference.ForConstructor;

import java.util.Locale;

public class Student {
    String name;
    int age;

    public Student(String str) {
        String[] arr = str.split("-");
        this.name = arr[0];
        this.age = Integer.parseInt(arr[1]);
    }
}
