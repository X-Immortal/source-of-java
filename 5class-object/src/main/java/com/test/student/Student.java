package com.test.student;

public class Student {
    private String name;
    private int age;

    // 若没有定义构造方法，虚拟机会自动添加默认空参的构造方法
    // 构造方法可以重载
    // 无论是否使用，都手动定义无参和全参两种构造方法
    public Student(){
        this.name = null;
        this.age = 0;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public String getName() {
        return name;
    }

    // this关键字: 调用该成员方法的对象的引用
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
