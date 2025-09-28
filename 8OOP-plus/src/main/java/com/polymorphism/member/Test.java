package com.polymorphism.member;

public class Test {
    public static void main(String[] args) {
        // 以多态的方式创建对象
        // Fu f = new Zi();
        Animal a = new Dog();
        // 调用成员变量: 编译看左边，运行也看左边
        // 父类中需要有对应成员
        // 访问的是父类中的成员
        System.out.println(a.name);

        // 调用成员方法: 编译看左边，运行看右边
        // 父类中需要有对应成员
        // 访问的是重写的方法
        a.show();

        // 本质: 成员变量不会覆盖，满足就近原则; 成员方法会覆盖，虚方法表中有什么就调用什么

        // 多态的弊端：无法调用子类的特有成员
        // 解决方法：强制类型转换
        if(a instanceof Dog){
            Dog d = (Dog)a;
            d.lookHome();
        } else if (a instanceof Cat) {
            Cat c = (Cat)a;
            c.catchMouse();
        }




    }
}
