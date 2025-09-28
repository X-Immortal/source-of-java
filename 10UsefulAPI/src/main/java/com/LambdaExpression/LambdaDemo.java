package com.LambdaExpression;

import java.util.Arrays;
import java.util.Comparator;

public class LambdaDemo {
    public static void main(String[] args) {
        // 匿名内部类写法
        method(new Swim() {
            @Override
            public void swimming() {
                System.out.println("游泳~");
            }
        });

        // lambda表达式写法
        // 只能改写函数式接口的匿名内部类
        // lambda表达式可视为匿名函数
        method(() -> System.out.println("游泳~~"));


        Integer[] arr = {2, 3, 1, 5, 6, 8, 9, 7, 4};
        // 匿名内部类
        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });
        // lambda表达式完整格式
        Arrays.sort(arr, (o1, o2) -> {
            return o2 - o1;
        });
        // lambda表达式简化格式
        Arrays.sort(arr, (o1, o2) -> o2 - o1);
    }

    public static void method(Swim s){
        s.swimming();
    }
}
