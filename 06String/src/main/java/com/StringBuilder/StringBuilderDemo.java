package com.StringBuilder;

// 可变对象，即容器
// 常用于拼接和反转
public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        // 底层实现: 字节数组
        // 类似于C-string
        // 默认创建容量为16的容器
        // 当添加元素时，容器可以自动扩容
        // 首先尝试: 原容量 * 2 + 2
        // 若不够大，则以添加后的长度为新容量
        System.out.println(sb.capacity());
        System.out.println(sb.length());

        // 添加元素
        sb.append("abc");
        sb.append(1);
        sb.append(2.3);
        sb.append(true);

        // 反转
        sb.reverse();

        // 获取长度
        int len = sb.length();

        // toString
        String str = sb.toString();
        System.out.println(str);

        String result = new StringBuilder().append(str).reverse().toString();
    }
}
