package com.ConsumerAndProductor.WaitAndNotify;

public class Test {
    public static void main(String[] args) {
        Productor productor = new Productor();
        Consumer consumer = new Consumer();

        productor.start();
        consumer.start();
    }
}
