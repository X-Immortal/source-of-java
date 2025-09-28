package com.Runnable;

public class RunnableDemo {
    public static void main(String[] args) {
        MyRun myRun = new MyRun();
        Thread t1 = new Thread(myRun, "线程1");
        Thread t2 = new Thread(myRun, "线程2");
        t1.start();
        t2.start();
    }
}
