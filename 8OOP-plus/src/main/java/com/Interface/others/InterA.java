package com.Interface.others;

public interface InterA {
    // public为默认修饰符，可以省略
    // default关键字: 接口中的默认方法
    // 默认方法不强制被重写
    public default void show1(){
        System.out.println("InterA --- 默认 --- show");
    }

    // 默认为抽象方法
    public abstract void method();

    // static: 静态方法
    // public可省略
    // 静态方法只能通过接口名调用，且不需要重写
    public static void show2(){
        System.out.println("InterA --- 静态 --- show");
    }
}
