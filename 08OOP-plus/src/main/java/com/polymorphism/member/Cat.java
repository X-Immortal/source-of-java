package com.polymorphism.member;

public class Cat extends Animal {
    String name = "猫";

    @Override
    public void show() {
        System.out.println("Cat --- show");
    }

    public void catchMouse(){
        System.out.println("猫抓老鼠");
    }
}
