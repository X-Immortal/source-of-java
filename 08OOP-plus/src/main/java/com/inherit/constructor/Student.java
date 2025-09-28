package com.inherit.constructor;

// 子类不继承父类的任何构造方法
public class Student extends Person {
    public Student(){
        // 子类所有构造方法都有一行默认代码
        // 即首先会调用父类的无参构造方法
        // 这一调用必须发生在构造方法的开头
        super();
        // 也可以用this()来调用本类的其他构造
        // 同样需要写在开头，且不用再写super()，因为本类的其他构造自带super()
    }

    public Student(String name, int age) {
        super(name, age);
    }
}
