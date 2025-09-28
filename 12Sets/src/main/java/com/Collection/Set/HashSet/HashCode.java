package com.Collection.Set.HashSet;

// 对象的哈希值为整数
public class HashCode {
    public static void main(String[] args) {
        // 默认情况下，根据对象的地址值计算哈希值(Object)
        // 一般需要重写hashCode()方法，根据对象的内容计算哈希值
        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("zhangsan", 23);

        // 只要内容相同，哈希值一定相同
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());

        // 在小部分情况下会发生哈希碰撞
        System.out.println("abc".hashCode());
        System.out.println("acD".hashCode());
    }
}
