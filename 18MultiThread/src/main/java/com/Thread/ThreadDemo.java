package com.Thread;

public class ThreadDemo {
    public static void main(String[] args) {
        // 创建线程
        MyThread t1 = new MyThread("线程1");
        MyThread t2 = new MyThread("线程2");
        // 启动线程
        t1.start();
        t2.start();
    }
}
