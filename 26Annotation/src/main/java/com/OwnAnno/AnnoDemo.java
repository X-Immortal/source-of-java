package com.OwnAnno;

// 单个属性可以不写属性名
@MyAnno2("abc")
public class AnnoDemo {
    String aaa;
    String bbb;

    @MyAnno1(name = "wuhan", age = 137)

    public void method1() {
        System.out.println("method1");
    }

    public void method2() {
        System.out.println("method2");
    }

    public static void main(String[] args) {

    }
}
