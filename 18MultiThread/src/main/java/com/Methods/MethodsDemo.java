package com.Methods;

import com.MyThread;

public class MethodsDemo {
    public static void main(String[] args) throws InterruptedException {
        // 线程默认名字为Thread-序号
        MyThread t1 = new MyThread();
        t1.start();

        MyThread t2 = new MyThread("飞机");
        MyThread t3 = new MyThread();
        t3.setName("坦克");
        t2.start();
        t3.start();

        // 虚拟机自动创建main线程来调用main方法
        System.out.println(Thread.currentThread().getName());

        System.out.println("11111111111");
        Thread.sleep(5000);
        System.out.println("22222222222");
    }
}
