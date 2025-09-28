package com.CodeBlock;

public class Student {
    private String name;
    private int age;

    // 构造代码块: 写在成员位置的代码块
    // 创建本类对象时，会先执行构造代码块，再执行构造方法
    // 现在淘汰了
//    {
//        System.out.println("开始创建对象了");
//    }

    // 静态代码块
    // 随着类的加载而加载，只执行一次
    // 常用于数据初始化
    static{
        System.out.println("静态代码块执行了");
    }

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Student{name = " + name + ", age = " + age + "}";
    }
}
