package com.Collection;

import java.util.*;

public class StrengthenedFor {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();
        collection.add("zhangsan");
        collection.add("lisi");
        collection.add("wangwu");

        // 增强for遍历集合
        // for(元素数据类型 变量名 : 集合)
        // str为临时变量，用来接收遍历到的每一个元素
        // collection.for
        // 实质为语法糖，底层仍为迭代器，但遍历时不可修改集合内容
        for(String str : collection){
            System.out.println(str);
        }
    }
}
