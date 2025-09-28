package com.Lock.SynchronizedKeyword;

public class MyThread extends Thread {
    static int ticket = 0;

    @Override
    public void run() {
        while (true) {
            // 同步代码块
            // 当一个线程执行同步代码块中的代码时，其他线程无法执行同步代码块中的代码
            // 相当于上了一个锁，只有线程执行完代码才会解锁
            // 括号中的内容为锁对象，必须是唯一的，通常为当前类的字节码文件
            // 通常将操作共享数据的代码置于同步代码块中，防止线程安全问题
            synchronized (MyThread.class) {
                if (ticket < 100) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    ticket++;
                    System.out.println(getName() + "正在卖第" + ticket + "张票!!!");
                }else {
                    break;
                }
            }
        }
    }
}
