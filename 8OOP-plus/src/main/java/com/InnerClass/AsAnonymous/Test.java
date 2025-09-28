package com.InnerClass.AsAnonymous;

public class Test {
    public static void main(String[] args) {
        // 匿名内部类(的对象)
        // 实现
        new Swim(){
            @Override
            public void swim() {
                System.out.println("重写了swim方法");
            }
        };

        // 继承
        new Animal(){
            @Override
            public void eat() {
                System.out.println("重写了eat方法");
            }
        };

        // 应用: 创建一次性对象
        method(
                new Animal(){
                    @Override
                    public void eat() {
                        System.out.println("狗吃骨头");
                    }
                }
        );

        // 拓展应用
        // 实现接口多态
        Swim s = new Swim(){
            @Override
            public void swim() {
                System.out.println();
            }
        };

        // 自身调用
        new Swim(){
            @Override
            public void swim() {
                System.out.println("游泳");
            }
        }.swim();
    }

    public static void method(Animal a){
        a.eat();
    }
}
