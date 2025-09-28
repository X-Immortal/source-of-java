package com.ImmutableSet;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
        // 创建不可变集合，只能查询不能修改
        List<String> list = List.of("张三", "李四", "王五", "赵六");
        list.forEach(str -> System.out.println(str));
//        list.remove("张三");会报错

        // 添加时必须保证元素不重复
        Set<String> set = Set.of("张三", "李四", "王五", "赵六");
        set.forEach(str -> System.out.println(str));
//        set.remove("张三");会报错

        // 添加时必须保证键不重复
        // Map.of最多只能添加10个键值对
        Map<String, String> map = Map.of("张三", "南京", "李四", "北京", "王五", "上海", "赵六", "广州");
        map.entrySet().forEach(entry -> System.out.println(entry.getKey() + ":" + entry.getValue()));
//        map.remove("张三");会报错

        Map<String, String> map2 = new HashMap<>();
        map2.put("张三", "南京");
        map2.put("李四", "北京");
        map2.put("王五", "上海");
        map2.put("赵六", "广州");
        Map<String, String> map3 = Map.ofEntries(map2.entrySet().toArray(new Map.Entry[0]));
        // 简化版
        Map<String, String> map4 = Map.copyOf(map2);
    }
}
