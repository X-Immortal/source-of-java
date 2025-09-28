package com.polymorphism.member;

public class Dog extends Animal{
    String name = "狗";

    @Override
    public void show() {
        System.out.println("Dog --- show");
    }

    public void lookHome(){
        System.out.println("狗看家");
    }
}
