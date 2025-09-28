package com.AccessModifier.demo1;

public class Animal {
    // 以下修饰符权限由小到大:
    // private修饰: 只能在本类中访问
    private String name1;
    // 无修饰符: 同包下的类也可以访问
    String name2;
    // protected修饰: 其他包的子类也可以访问
    protected String name3;
    // public修饰: 任何类都能用
    public String name4;
    // 常用private和public

    public void show(){
        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name3);
        System.out.println(name4);
    }
}
