package com.Interface.demo;

// implements关键字: 接口的实现
// 实现接口的类称为实现类
// Java支持多实现，不同接口间用","隔开
// 一个类可以同时继承父类和实现接口
// 不论继承还是实现，必须重写所有抽象方法
public class Frog extends Animal implements Swim{

    public Frog(){
    }

    public Frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("青蛙在吃虫子");
    }

    @Override
    public void swim() {
        System.out.println("青蛙在蛙泳");
    }
}
