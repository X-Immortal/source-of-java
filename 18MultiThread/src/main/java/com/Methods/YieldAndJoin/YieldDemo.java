package com.Methods.YieldAndJoin;

public class YieldDemo {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1("飞机");
        MyThread1 t2 = new MyThread1("坦克");

        t1.start();
        t2.start();
    }
}
