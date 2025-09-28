package com.ThreadPool;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class MyThreadPool {
    public static void main(String[] args) {
        // 自定义线程池
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                3, // 核心线程数量
                6, // 最大线程数量，必须大于等于核心线程数量
                60, // 空闲线程最大存货时间
                TimeUnit.SECONDS, // 时间单位
                new ArrayBlockingQueue<>(3), // 创建阻塞队列
                Executors.defaultThreadFactory(), // 创建线程工厂
                new ThreadPoolExecutor.AbortPolicy() // 任务拒绝策略
        );

        System.out.println(Runtime.getRuntime().availableProcessors());
    }
}
