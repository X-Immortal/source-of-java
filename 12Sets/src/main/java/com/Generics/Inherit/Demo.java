package com.Generics.Inherit;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class Demo {
    public static void main(String[] args) {
        // 带泛型的数据不可直接实现多态
        // 只能传入相同类型的列表
        method1(new ArrayList<Ye>());
//        method1(new ArrayList<Fu>());
//        method1(new ArrayList<Zi>());

        List<Ye> list = new ArrayList<>();
        // 由泛型规定的数据内容可以实现多态
        list.add(new Ye());
        list.add(new Fu());
        list.add(new Zi());

        method2(new ArrayList<Zi>());
        // 不可传入不在继承体系内的对象
//        method2(new ArrayList<Student>());

    }

    public static void method1(ArrayList<Ye> list){

    }

    // 泛型的通配符，用于将泛型限定在某个继承体系中
    // <? extends E> 表示只能接收E及其所有子类
    public static void method2(ArrayList<? extends Ye> list) {

    }

    // <? super E> 表示只能接收E及其所有父类
    public static void method3(ArrayList<? super Zi> list) {

    }

    // <?> 表示能接收任何类型
    public static void method4(ArrayList<?> list) {
    }
}
