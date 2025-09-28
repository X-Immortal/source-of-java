package com.polymorphism.demo;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("张三");
        s.setAge(18);

        Teacher t = new Teacher();
        t.setName("王建国");
        t.setAge(30);

        Administrator admin = new Administrator();
        admin.setName("管理员");
        admin.setAge(35);

        register(s);
        register(t);
        register(admin);
    }

    // 这个方法要能处理三个子类
    // 多态的优势：以父类为形参的方法可以接收所有子类对象
    public static void register(Person p){
        p.show();
    }
}
