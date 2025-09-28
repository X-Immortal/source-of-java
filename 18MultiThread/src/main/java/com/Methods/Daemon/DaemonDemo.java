package com.Methods.Daemon;

public class DaemonDemo {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        MyThread2 t2 = new MyThread2();

        t1.setName("女神");
        t2.setName("备胎");

        // 把第二个线程设置为守护线程(备胎线程)
        t2.setDaemon(true);

        // 当非守护线程执行完毕后，守护线程会陆续结束(可能继续运行一小段)
        t1.start();
        t2.start();
    }
}
