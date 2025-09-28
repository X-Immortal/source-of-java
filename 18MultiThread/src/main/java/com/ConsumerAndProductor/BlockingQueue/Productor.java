package com.ConsumerAndProductor.BlockingQueue;

import java.util.concurrent.BlockingQueue;

public class Productor extends Thread {
    BlockingQueue<String> queue;

    public Productor(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // put的底层已上锁，无需手动上锁
                queue.put("production");
                System.out.println("product");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
