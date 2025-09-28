package com.Interface.others;

public class InterImpl implements InterA, InterB {

    @Override
    public void method() {
        System.out.println("实现类重写的抽象方法");
    }

    // 如果多个接口中存在同名默认方法，则必须重写
    @Override
    public void show1() {
        System.out.println("重写接口中的默认方法");
    }
}
