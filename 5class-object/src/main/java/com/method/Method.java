package com.method;

public class Method {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }

    // 方法的重载
    // 方法名相同，但形参的数量、类型或顺序不同
    // 设计比较两个整数是否相同的方法，要求兼容所有整数类型
    public static boolean compare(byte num1, byte num2) {
        return num1 == num2;
    }

    public static boolean compare(short num1, short num2) {
        return num1 == num2;
    }

    public static boolean compare(int num1, int num2) {
        return num1 == num2;
    }

    public static boolean compare(long num1, long num2) {
        return num1 == num2;
    }
}