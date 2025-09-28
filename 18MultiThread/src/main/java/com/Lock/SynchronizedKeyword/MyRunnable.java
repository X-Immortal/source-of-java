package com.Lock.SynchronizedKeyword;

public class MyRunnable implements Runnable {

    int ticket = 0;

    // 同步方法
    // 静态方法的锁对象为当前类的字节码文件
    // 非静态方法的锁对象为this
    // StringBuffer中所有方法都为同步方法，是线程安全的
    public synchronized boolean method() {
        if (ticket == 100) {
            return true;
        }
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        ticket++;
        System.out.println(Thread.currentThread().getName() + "正在卖第" + ticket + "张票！！！");
        return false;
    }

    @Override
    public void run() {
        while (true) {
            if (method()) break;
        }
    }
}
