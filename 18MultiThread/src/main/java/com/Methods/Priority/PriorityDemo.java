package com.Methods.Priority;

import com.MyThread;

// Java中线程采取抢占式调度
public class PriorityDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("飞机");
        MyThread t2 = new MyThread("坦克");

        // 线程优先级默认为5
        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        System.out.println(Thread.currentThread().getPriority());

        // 优先级代表线程抢占到CPU的概率
        t1.setPriority(1);
        t2.setPriority(10);

        t1.start();
        t2.start();
    }
}
