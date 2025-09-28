package com.Generics.Class;

import com.Generics.Method.ListUtil;

import java.util.ArrayList;

public class GenericsDemo {
    public static void main(String[] args) {
        MyArrayList<String> list1 = new MyArrayList<>();
        list1.add("aaa");
        list1.add("bbb");
        list1.add("ccc");
        System.out.println(list1);
    }
}
