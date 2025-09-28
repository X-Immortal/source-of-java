package com.ConsumerAndProductor.WaitAndNotify;

public class Consumer extends Thread {
    @Override
    public void run() {
        while (true) {
            synchronized (Controller.lock) {
                if (Controller.runTimes == 0) {
                    break;
                } else {
                    if (Controller.flag == 0) {
                        // 唤醒锁绑定的所有线程
                        Controller.lock.notifyAll();
                        // 将当前线程和锁进行绑定
                        try {
                            Controller.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        Controller.runTimes--;
                        System.out.println("consume: " + Controller.runTimes);
                        Controller.flag = 0;
                        Controller.lock.notifyAll();
                    }
                }
            }
        }
    }
}
