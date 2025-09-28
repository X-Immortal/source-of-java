package com.StringJoiner;

import java.util.StringJoiner;

// jdk8及以上
public class StringJoinerDemo {
    public static void main(String[] args) {
        StringJoiner sj1 = new StringJoiner("---");

        // 添加元素
        sj1.add("aaa").add("bbb").add("ccc");

        StringJoiner sj2 = new StringJoiner(", ", "[", "]");

        sj2.add("aaa").add("bbb").add("ccc");
        int len = sj2.length();


    }
}
