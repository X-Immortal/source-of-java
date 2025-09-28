package com.MethodReference.ForStatic;

import java.util.*;

// 方法引用: 将已有方法作为函数式接口中抽象方法的方法体
public class ForStaticDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "1", "2", "3", "4", "5");
        list.stream().map(Integer::parseInt).forEach(i -> System.out.println(i));
    }
}
