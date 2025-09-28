package com.Collection.Set.HashSet.LinkedHashSet;

import com.Collection.Set.HashSet.Student;

import java.util.HashSet;
import java.util.LinkedHashSet;

// HashSet的子类，在底层通过链表记录了数据存入的顺序
// 读取与存入顺序一致
public class LinkedHashSetDemo {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 24);
        Student s3 = new Student("wangwu", 25);
        Student s4 = new Student("zhangsan", 23);

        LinkedHashSet<Student> hs = new LinkedHashSet<>();

        System.out.println(hs.add(s1));
        System.out.println(hs.add(s2));
        System.out.println(hs.add(s3));
        System.out.println(hs.add(s4));
        System.out.println(hs);
    }
}
