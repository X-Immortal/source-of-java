package com.Collection;

import java.util.*;

public class LambdaForEach {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();
        collection.add("zhangsan");
        collection.add("lisi");
        collection.add("wangwu");

        // 遍历时不可修改集合内容
        // 底层为增强for，本质上为迭代器
        collection.forEach(str -> System.out.println(str));
    }
}
