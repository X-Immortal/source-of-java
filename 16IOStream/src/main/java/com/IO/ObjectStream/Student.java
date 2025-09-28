package com.IO.ObjectStream;

import java.io.Serial;
import java.io.Serializable;

// Serializable为标记型接口，表示当前类可以被序列化
public class Student implements Serializable {
    @Serial
    // 固定版本号，防止因类更改导致反序列化失败
    private static final long serialVersionUID = -6423122183376040680L;

    private String name;
    private int age;
    // transient: 瞬态
    // 被修饰的属性不会被序列化
    private transient String address;


    public Student() {
    }

    public Student(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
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

    /**
     * 获取
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * 设置
     * @param address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    public String toString() {
        return "Student{name = " + name + ", age = " + age + ", address = " + address + "}";
    }
}
