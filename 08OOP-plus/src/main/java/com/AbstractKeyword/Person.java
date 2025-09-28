package com.AbstractKeyword;

// 抽象类:
// 当类中存在抽象方法时，该类必须定义为抽象类
// 但抽象类中不一定有抽象方法
// 抽象类可以有构造方法
// 抽象类没有对象
// 抽象类的子类要么重写所有抽象方法，要么也是抽象类
public abstract class Person {
    private String name;
    private int age;

    // 构造方法的作用: 创建子类对象时供子类调用，为本类成员变量赋值
    public Person() {}

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 抽象方法: 无方法体，子类必须重写方法
    public abstract void work();
}
