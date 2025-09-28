package com.InnerClass.AsLocal;

public class Outer {
    int b = 20;

    public void show(){
        int a = 10;

        // 局部内部类
        // 可以用final等修饰，与局部变量相同
        class Inner{
            String name;
            int age;

            public void method1(){
                System.out.println("局部内部类中的method1方法");
                System.out.println(a);
                System.out.println(b);
            }
        }

        Inner i = new Inner();
        System.out.println(i.name);
        System.out.println(i.age);
        i.method1();
    }
}
