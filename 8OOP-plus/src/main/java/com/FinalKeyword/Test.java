package com.FinalKeyword;

public class Test {
    public static void main(String[] args) {
        // final修饰变量: 相当于C语言中的const
        // 常量的命名规则:
        // 全部大写，单词之间用下划线连接
        final int a = 10;
        System.out.println(a);
        // a = 20; 不合法
    }
}

// String的底层实现:
// private final byte[] value;
// final关键字保证了value引用的数组不可改变
// 使用private关键字，同时类中没有对应的get方法，保证了value引用的数组无法被直接访问，也就无法直接更改
// 综上，String是不可变类型