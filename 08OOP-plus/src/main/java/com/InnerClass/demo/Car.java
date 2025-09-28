package com.InnerClass.demo;

// 外部类
public class Car {
    private String carName;
    int carAge;
    String carColor;

    public void show(){
        System.out.println(carName);
        // 外部类要访问内部类的成员必须创建对象
        System.out.println();
    }

    // 成员内部类
    class Engine{
        String engineName;
        int engineAge;

        public void show(){
            System.out.println(engineName);
            // 内部类可以直接访问外部类的成员
            System.out.println(carName);
        }
    }
}
