package com;

// 压制所有警告
@SuppressWarnings("all")
public class AnnotationDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        method1();
    }

    // 表示方法已过时，可以使用，但有替代方案
    @Deprecated
    public static void method1() {
        System.out.println("看看我执行了吗");
    }

    // 表示方法重写
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
