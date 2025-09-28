package com.test.student;

public class StudentTest {
    public static void main(String[] args) {
        // 创建对象
        // 调用空参的构造方法
//        Student s = new Student();
        // 创建对象时，虚拟机自动调用构造方法
        Student s = new Student("zhangsan", 23);

        System.out.println(s.getName());
        System.out.println(s.getAge());

    }
}
