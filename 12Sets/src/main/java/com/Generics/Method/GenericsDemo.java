package com.Generics.Method;

import java.util.ArrayList;

public class GenericsDemo {
    public static void main(String[] args) {
        ArrayList<String> list2 = new ArrayList<>();
        // 泛型方法在被调用时确定类型
        ListUtil.addAll(list2, "aaa", "bbb", "ccc", "ddd");
        System.out.println(list2);
    }
}
