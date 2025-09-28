package com.ArrayList;

import java.util.ArrayList;

// 集合只能存储引用数据类型
// 若要存储基本数据类型，需要转化为其包装类
// 集合的长度可变，可以根据存储元素的数量自动变化
public class ArrayListDemo {
    public static void main(String[] args) {
        // 泛型: 限定集合中存储数据的类型
        // jdk7前:
        // ArrayList<String> list = new ArrayList<String>();
        // jdk7后:
        // 初始长度为0
        ArrayList<String> list = new ArrayList<>();
        // 打印对象为存储内容
        // 用[]包裹数据
        System.out.println(list);

        // 添加元素
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");

        // 删除
        boolean result1 = list.remove("aaa");
        String result2 = list.remove(0);

        // 修改
        String result3 = list.set(0, "ddd");

        // 查询
        String result4 = list.get(0);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        // 包装类
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        System.out.println(list1);

        ArrayList<Character> list2 = new ArrayList<>();
        ArrayList<Double> list3 = new ArrayList<>();


    }
}
