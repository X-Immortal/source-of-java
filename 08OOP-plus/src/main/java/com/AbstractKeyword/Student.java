package com.AbstractKeyword;

public class Student extends Person {

    public Student(){}

    public Student(String name, int age) {
        // 调用父类(抽象类)的构造方法
        super(name, age);
    }

    @Override
    public void work() {
        System.out.println("学生的工作是学习");
    }
}
