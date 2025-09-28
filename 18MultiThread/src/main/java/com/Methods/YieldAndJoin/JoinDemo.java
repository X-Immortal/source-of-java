package com.Methods.YieldAndJoin;

public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        MyThread2 t = new MyThread2("土豆");
        t.start();

        // 把t线程插入到当前线程之前
        t.join();
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + i);
        }
    }
}
