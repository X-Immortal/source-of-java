package com;

public class JUnitDemo {
    public void method1() {
        System.out.println(2 / 0);
    }

    public void method2() {
        int a = 10;
        int b = 20;
        int result = a + b;
        System.out.println(result);
    }

    public int add(int a, int b) {
        return a + b;
    }
}
