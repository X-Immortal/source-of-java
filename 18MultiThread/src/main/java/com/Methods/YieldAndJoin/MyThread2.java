package com.Methods.YieldAndJoin;

public class MyThread2 extends Thread {
    public MyThread2() {
        super();
    }

    public MyThread2(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(getName() + "@" + i);

            // 表示出让当前CPU的执行权
            Thread.yield();
        }
    }
}
