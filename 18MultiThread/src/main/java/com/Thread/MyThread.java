package com.Thread;

// 创建Thread的子类
public class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }

    public MyThread() {
        super();
    }

    // 重写run方法，表示线程的执行内容
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(this.getName() + "Hello World!");
        }
    }
}
