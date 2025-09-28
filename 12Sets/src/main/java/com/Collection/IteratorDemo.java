package com.Collection;

import java.util.*;

public class IteratorDemo {
    public static void main(String[] args)
    {
        Collection<String> collection = new ArrayList<>();
        collection.add("aaa");
        collection.add("bbb");
        collection.add("ccc");
        collection.add("ddd");

        // 创建迭代器对象，初始时指针指向首元素
        Iterator<String> iterator = collection.iterator();
        // 判断当前指针是否已达到末尾
        while(iterator.hasNext()){
            // 获取当前指针指向的元素，并移动指针
            String str = iterator.next();
            if("bbb".equals(str)){
                // collection.remove(str);
                // 迭代器遍历时不能直接对集合增加或删除元素
                // 只能使用迭代器的remove方法
                iterator.remove();
            }
        }
        // 遍历完成后，迭代器废弃，若要再次遍历需重新创建
        System.out.println(collection);
    }
}
