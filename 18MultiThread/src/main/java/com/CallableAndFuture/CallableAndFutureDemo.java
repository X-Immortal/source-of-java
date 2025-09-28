package com.CallableAndFuture;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

// 可获取多线程运行的结果
public class CallableAndFutureDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // 多线程要执行的任务
        MyCallable mc = new MyCallable();
        // 管理多线程运行的结果
        FutureTask<Integer> ft = new FutureTask<>(mc);
        Thread t1 = new Thread(ft, "线程1");
        t1.start();
        System.out.println(ft.get());
    }
}
