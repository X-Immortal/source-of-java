package com.InnerClass.AsStatic;

public class Outer {
    int a = 10;
    static int b = 20;

    // 静态内部类
    // 只能访问外部类的静态成员
    static class Inner{
        public void show1(){
            System.out.println("非静态方法");
        }

        public static void show2(){
            System.out.println("静态方法");
        }
    }
}
