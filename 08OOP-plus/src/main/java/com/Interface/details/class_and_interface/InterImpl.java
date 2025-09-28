package com.Interface.details.class_and_interface;

// 若不同接口中有同名的抽象方法，只需重写一次即可
public class InterImpl implements Inter1, Inter2 {
    @Override
    public void method1() {
        System.out.println("method1");
    }

    @Override
    public void method2() {
        System.out.println("method2");
    }

    @Override
    public void method3() {
        System.out.println("method3");
    }

    @Override
    public void method4() {
        System.out.println("method4");
    }
}
