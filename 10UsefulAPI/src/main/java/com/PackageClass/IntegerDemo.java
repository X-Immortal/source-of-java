package com.PackageClass;

import java.util.Scanner;

public class IntegerDemo {
    public static void main(String[] args) {
        // Integer i1 = Integer.valueOf(10);
        // 自动装箱
        Integer i1 = 10;

        // int i2 = Integer.valueOf(10).intValue();
        // 自动拆箱
        int i2 = Integer.valueOf(10);
        // 自动拆箱
        System.out.println(Integer.valueOf(10) + Integer.valueOf(10));

        System.out.println(Integer.toBinaryString(100));
        System.out.println(Integer.toOctalString(100));
        System.out.println(Integer.toHexString(100));
        System.out.println(Integer.parseInt("123") + 1);

        String[] input = new Scanner(System.in).nextLine().split(" +");
        int num1 = Integer.parseInt(input[0]);
        int num2 = Integer.parseInt(input[1]);
        System.out.println(num1);
        System.out.println(num2);
    }
}
