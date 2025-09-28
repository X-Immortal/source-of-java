package com.ConsumerAndProductor.WaitAndNotify;

public class Productor extends Thread {
    @Override
    public void run() {
        while (true) {
            synchronized (Controller.lock) {
                if (Controller.runTimes == 0) {
                    break;
                } else {
                    if (Controller.flag == 1) {
                        Controller.lock.notifyAll();
                        try {
                            Controller.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        System.out.println("product");
                        Controller.flag = 1;
                        Controller.lock.notifyAll();
                   }
                }
            }
        }
    }
}
