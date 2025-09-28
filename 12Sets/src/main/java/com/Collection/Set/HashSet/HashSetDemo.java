package com.Collection.Set.HashSet;

import java.util.HashSet;

// 底层: 哈希表(数组+链表+红黑树)
// 利用哈希函数将对象映射到数组的索引
// 当发生哈希碰撞时，数组中单一元素转为链表，哈希值相同的对象存储在链表中
// 当规模达到一定程度时，链表转为红黑树
// 读取顺序与存入顺序不同
// 自定义对象必须重写equals和hashCode方法，便于哈希表的存储
public class HashSetDemo {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 24);
        Student s3 = new Student("wangwu", 25);
        Student s4 = new Student("zhangsan", 23);

        HashSet<Student> hs = new HashSet<>();

        System.out.println(hs.add(s1));
        System.out.println(hs.add(s2));
        System.out.println(hs.add(s3));
        System.out.println(hs.add(s4));
        System.out.println(hs);
    }
}
