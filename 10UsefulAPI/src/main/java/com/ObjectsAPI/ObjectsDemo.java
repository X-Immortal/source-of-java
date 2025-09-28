package com.ObjectsAPI;

import java.util.Objects;

public class ObjectsDemo {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("zhangsan", 23);
        System.out.println(s1.equals(s2));
        // 先判断调用者是否为空指针，然后再调用对象的equals方法
        System.out.println(Objects.equals(s1, s2));
    }
}
