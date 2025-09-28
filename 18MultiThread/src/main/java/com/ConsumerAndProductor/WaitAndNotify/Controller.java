package com.ConsumerAndProductor.WaitAndNotify;

public class Controller {
    public static int flag = 0;
    public static int runTimes = 10;
    public static final Object lock = new Object();
}
