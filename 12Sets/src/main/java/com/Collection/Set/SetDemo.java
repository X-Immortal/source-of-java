package com.Collection.Set;

import java.util.*;

// Set: 无序，无索引，不可重复
public class SetDemo {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        // 第一次添加则成功，重复添加则失败
        System.out.println(set.add("张三"));
        System.out.println(set.add("张三"));
        System.out.println(set.add("李四"));
        System.out.println(set.add("王五"));
        System.out.println(set);

        // 迭代器遍历
        Iterator<String> itr = set.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 增强for遍历
        for (String str : set) {
            System.out.println(str);
        }

        // lambda表达式遍历
        set.forEach(str -> System.out.println(str));
    }
}
