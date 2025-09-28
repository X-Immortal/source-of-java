package com.Collection.List;

import java.util.*;

// List系列集合: 有序、有索引、可重复
public class ListDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        System.out.println(list);

        // 在指定索引处添加元素
        list.add(1, "QQQ");
        System.out.println(list);

        // 根据索引删除元素
        System.out.println(list.remove(0));
        System.out.println(list);

        List<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(2);
        list2.add(3);
        // 重载时优先调用参数类型相同的方法
        System.out.println(list2.remove(1));
        System.out.println(list2.remove(Integer.valueOf(1)));
        System.out.println(list2);

        System.out.println(list.set(0, "qqq"));
        System.out.println(list);

        // 根据索引获取元素
        System.out.println(list.get(0));
    }
}
