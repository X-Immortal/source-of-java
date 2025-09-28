package com.InnerClass.AsMember;

public class Test {
    public static void main(String[] args) {
        // 创建成员内部类的对象
        Outer.Inner oi = new Outer().new Inner();
        Outer o = new Outer();
        Outer.Inner inner = o.getInner();
    }
}
