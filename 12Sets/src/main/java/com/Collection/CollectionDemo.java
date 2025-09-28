package com.Collection;

import java.util.*;

// Collection是单列集合的顶层接口
public class CollectionDemo {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();
        // List系列永远返回true，Set系列添加重复元素时返回false
        collection.add("aaa");
        collection.add("bbb");
        collection.add("ccc");
        System.out.println(collection);

        collection.clear();
        System.out.println(collection);

        collection.add("aaa");
        collection.add("bbb");
        collection.add("ccc");
        System.out.println(collection.remove("aaa"));
        System.out.println(collection);

        // contains底层实现依赖于equals方法，所以在集合存储的类中必须重写equals方法
        System.out.println(collection.contains("aaa"));
        System.out.println(collection.contains("bbb"));

        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 24);
        Student s3 = new Student("wangwu", 25);

        Collection<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        Student s4 = new Student("zhangsan", 23);
        System.out.println(students.contains(s4));

        System.out.println(collection.isEmpty());
        System.out.println(collection.size());
    }
}
