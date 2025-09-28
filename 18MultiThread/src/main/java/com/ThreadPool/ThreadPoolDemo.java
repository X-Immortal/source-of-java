package com.ThreadPool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolDemo {
    public static void main(String[] args) {
        // 无上限的线程池
        ExecutorService pool1 = Executors.newCachedThreadPool();

        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());

//        pool1.shutdown();

        // 最多创建3个线程
        ExecutorService pool2 = Executors.newFixedThreadPool(3);

        pool2.submit(new MyRunnable());
        pool2.submit(new MyRunnable());
        pool2.submit(new MyRunnable());
        // 线程池中已达到线程数量上限，且无空线程，则多余任务排队等待
        pool2.submit(new MyRunnable());
        pool2.submit(new MyRunnable());

//        pool2.shutdown();
    }
}
