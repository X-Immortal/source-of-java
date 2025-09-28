package com.Collection.List;

import java.util.*;

public class ForEach {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

        for (String s : list) {
            System.out.println(s);
        }

        list.forEach(s -> System.out.println(s));

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        // 列表迭代器，初始时指向首元素
        ListIterator<String> listIterator = list.listIterator();
        // 遍历过程可以添加元素
        while(listIterator.hasNext()){
            String str = listIterator.next();
            if("bbb".equals(str)){
                // list.add("qqq");不可用
                listIterator.add("qqq");
            }
            System.out.println(str);
        }
    }
}
