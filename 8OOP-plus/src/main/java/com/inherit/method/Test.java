package com.inherit.method;

// 采用虚方法表的方式继承成员方法
// 非private, 非final, 非static修饰的方法会加入虚方法表
// 每次继承时，子类会从父类中拷贝虚方法表，再将本类符合条件的方法加入
// 只有虚方法可以继承
public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        s.lunch();
    }
}

class Person {
    public void eat(){
        System.out.println("吃米饭，吃菜");
    }

    public void drink(){
        System.out.println("喝开水");
    }
}

class Student extends Person {

    // this为每个非静态方法的默认形参，由虚拟机自动传参
    public void lunch(Student this) {
        // this.eat();
        eat();
        // this.drink();
        drink();

        super.eat();
        super.drink();
    }

}

class OverseasStudent extends Person {
    public void lunch() {
        // this: 按照就近原则访问成员
        // 若本类中有方法则调用本类，若无则调用父类
        this.eat();
        this.drink();

        // super: 直接访问父类成员
        super.eat();
        super.drink();
    }

    // 方法的重写
    // 父类的方法不能满足子类现在的需求
    // 本质：重写的方法会覆盖虚方法表 -> 只有虚方法表中的方法才能重写
    // 重写方法的名称和形参列表必须与父类一致
    // 子类访问权限必须大于等于父类:
    // 无修饰符 < protected < public
    // 子类返回值类型必须小于等于父类(继承关系中, 子类 < 父类)
    // 尽可能保持一致即可

    // @Override: 注解，告知编译器此处为重写的方法，编译器将检查其语法
    @Override
    public void eat() {
        System.out.println("吃意大利面");
    }

    @Override
    public void drink() {
        System.out.println("喝凉水");
    }
}
