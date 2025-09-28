package com.PackageClass;

public class Exercise {
    public static int parseInt(String str) {
        if(str == null){
            return 0;
        }
        if(!str.matches("[1-9]\\d{0,9}")){
            return 0;
        }
        int number = 0;
        for (int i = 0; i < str.length(); i++) {
            number = number * 10 + str.charAt(i) - '0';
        }
        return number;
    }

    public static void main(String[] args) {
        System.out.println(parseInt("123456789"));
    }
}
