package com.ConsumerAndProductor.BlockingQueue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

// 阻塞队列
public class BlockingQueueDemo {
    public static void main(String[] args) {
        // 有界阻塞队列
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(1);

        Thread productor = new Productor(queue);
        Thread consumer = new Consumer(queue);

        productor.start();
        consumer.start();
    }
}
