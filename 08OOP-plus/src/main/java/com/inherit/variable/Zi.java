package com.inherit.variable;

// extends关键字: 表示继承关系
// Java只支持单继承，但可以多层继承
// 成员变量可以全部继承，即使是private
public class Zi extends Fu {
    String name = "Zi";
    public void ziShow(){
        String name = "ziShow";
        System.out.println(name);
        // this关键字: 本类对象
        System.out.println(this.name);
        // super关键字: 仅用于访问直接父类成员
        System.out.println(super.name);
    }
}
