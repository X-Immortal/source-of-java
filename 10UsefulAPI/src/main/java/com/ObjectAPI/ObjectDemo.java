package com.ObjectAPI;

public class ObjectDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        Object obj = new Object();
        // Object类中的toString(): 完整类名+地址哈希
        System.out.println(obj.toString()); // java.lang.Object@1eb44e46
        System.out.println(obj); // 结果同上
        // System: 类名  out: 静态变量
        // System.out: 打印的对象
        // sout()底层会调用对象的toString()
        // 若要打印对象的属性值，则重写toString()


        // Object类中的equals(): 只比较地址值
        // 一般都需要重写equals(), 改为比较属性值
        String s = "abc";
        StringBuilder sb = new StringBuilder("abc");
        System.out.println(s.equals(sb)); // 类型不同，返回false
        System.out.println(sb.equals(s)); // StringBuilder类中没有重写equals(), 因此直接比较地址值

        int[] data = {1, 2, 3, 4, 5};
        User u1 = new User(1, "zhangsan", "1234qwer", "girl11", data);
        // 重写clone(), 实现Cloneable, 才能调用clone()
        // 拷贝会产生一个新对象, 但为浅拷贝
        User u2 = (User) u1.clone();
        System.out.println(u1);
        System.out.println(u2);
    }
}
