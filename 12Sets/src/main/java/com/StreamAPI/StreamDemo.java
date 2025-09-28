package com.StreamAPI;

import java.util.*;
import java.util.stream.*;

public class StreamDemo {
    public static void main(String[] args) {
        // 单列集合
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "a", "b", "c", "d", "e");
        list.stream().forEach(s -> System.out.println(s)); // 获取stream流
        System.out.println();
        // 双列集合
        HashMap<String, Integer> map = new HashMap<>();
        map.put("aaa", 111);
        map.put("bbb", 222);
        map.put("ccc", 333);
        map.put("ddd", 444);
        map.keySet().stream().forEach(s -> System.out.println(s)); // 获取stream流
        System.out.println();
        map.entrySet().stream().forEach(s -> System.out.println(s));
        System.out.println();
        // 数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Arrays.stream(arr).forEach(s -> System.out.println(s));
        System.out.println();
        // 零散数据
        Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).forEach(s -> System.out.println(s));
        System.out.println();


        // 中间方法
        // 流的操作不影响原集合
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "张无忌", "周芷若", "赵敏", "张强", "张三丰", "张翠山", "张良", "王二麻子", "谢广坤");
        // 过滤
        list2.stream()
                .filter(s -> s.startsWith("张"))
                .filter(s -> s.length() == 3)
                .forEach(s -> System.out.println(s));
        // 获取前几个元素
        list2.stream().limit(3).forEach(s -> System.out.println(s));
        System.out.println();
        // 跳过前几个元素
        list2.stream().skip(3).forEach(s -> System.out.println(s));
        System.out.println();
        // 去重
        // 底层使用HashSet，依赖hashCode和equals方法
        ArrayList<String> list3 = new ArrayList<>(list2);
        list3.add(1, "张无忌");
        list3.add(1, "张无忌");
        list3.stream().distinct().forEach(s -> System.out.println(s));
        System.out.println();
        // 合并
        // 数据类型尽可能一致
        Stream.concat(list2.stream(), list3.stream()).forEach(s -> System.out.println(s));
        System.out.println();
        // 转换流中的数据类型
        ArrayList<String> list4 = new ArrayList<>();
        Collections.addAll(list4, "张无忌-15", "周芷若-14", "赵敏-13", "张强-20", "张三丰-100", "张翠山-40", "张良-35", "王二麻子-37", "谢广坤-21");
        list4.stream().map(s -> Integer.parseInt(s.split("-")[1])).forEach(s -> System.out.println(s));
        System.out.println();


        // 终结方法
        // 遍历
        list2.stream().forEach(s -> System.out.println(s));
        System.out.println();
        // 统计
        System.out.println(list2.stream().count());
        System.out.println();

        // 收集到数组
        // 空参为默认数组
        Object[] arr1 = list2.stream().toArray();
        System.out.println(Arrays.toString(arr1));
        System.out.println();
        // 可传递lambda表达式规定数组类型
        String[] arr2 = list2.stream().toArray(len -> new String[len]);
        System.out.println(Arrays.toString(arr2));
        System.out.println();

        // 收集到集合
        ArrayList<String> list5 = new ArrayList<>();
        Collections.addAll(list5, "张无忌-男-15", "张无忌-男-15", "周芷若-女-14", "赵敏-女-13", "张强-男-20",
                "张三丰-男-100", "张翠山-男-40", "张良-男-35", "王二麻子-男-37", "谢广坤-男-41");
        List<String> newList = list5.stream()
                .filter(s -> Objects.equals(s.split("-")[1], "男"))
                .collect(Collectors.toList());
        System.out.println(newList);
        System.out.println();
        // 转为Set集合可去重
        Set<String> newSet = list5.stream()
                .filter(s -> Objects.equals(s.split("-")[1], "男"))
                .collect(Collectors.toSet());
        // 必须保证键不重复，但也可指定合并方式
        Map<String, Integer> newMap = list5.stream()
                .filter(s -> Objects.equals(s.split("-")[1], "男"))
                .collect(Collectors.toMap(
                        key -> key.split("-")[0],
                        value -> Integer.parseInt(value.split("-")[2])));
    }
}
