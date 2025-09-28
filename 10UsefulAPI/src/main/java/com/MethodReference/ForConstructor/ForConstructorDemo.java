package com.MethodReference.ForConstructor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ForConstructorDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌-15", "周芷若-14", "赵敏-13", "张强-20", "张三丰-100", "张翠山-40", "张良-35", "王二麻子-37", "谢广坤-21");
        // 引用类的构造方法
        List<Student> newList = list.stream()
                .map(Student::new)
                .collect(Collectors.toList());
        System.out.println(newList);


        // 引用数组的构造方法
        ArrayList<Integer> list2 = new ArrayList<>();
        Collections.addAll(list2, 1, 2, 3, 4, 5);
        // 数组类型要跟流中数据类型保持一致
        Integer[] arr = list2.stream().toArray(Integer[]::new);
    }
}
