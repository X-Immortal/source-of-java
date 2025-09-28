package com.InnerClass.AsMember;

// 外部类
public class Outer {
    private int a = 10;

    // 成员内部类，可以被权限修饰符和static修饰
    class Inner{
        private int a = 20;

        public void show(){
            int a = 30;
            System.out.println(a);
            System.out.println(this.a);
            // 内部类对象中会自动存储Outer.this，用于记录其外部类对象的引用
            System.out.println(Outer.this.a);
        }
    }

    public Inner getInner(){
        return new Inner();
    }
}
