package com.String.Demo;

import java.util.Scanner;

// 字符串为不可变对象
public class StringDemo {
    public static void main(String[] args) {
        // 1.直接赋值
        // 类似于C语言中的字符串字面量
        String s1 = "abc";
        System.out.println(s1);

        // 2.new + 构造方法
        // 每使用一次new就在堆中开一个新对象
        String s2 = new String(); // ""
        System.out.println("@" + s2 + "!");

        String s3 = new String("abc");
        System.out.println(s3);

        // 需求: 修改字符串的内容
        // "abc" --> {'a', 'b', 'c'} --> {'Q', 'b', 'c'}
        char[] chs = {'a', 'b', 'c', 'd'};
        String s4 = new String(chs);
        System.out.println(s4);

        // 在网络中传输的数据都是字节信息
        // 类似于C-string
        byte[] bytes = {97, 98, 99, 100};
        String s5 = new String(bytes);
        System.out.println(s5);


        // 字符串的比较
        String s6 = new String("abc");
        String s7 = "abc";
        System.out.println(s6.equals(s7));
        System.out.println(s6.equalsIgnoreCase(s7)); // 忽略大小写

        Scanner sc = new Scanner(System.in);
        String str = sc.next(); // new出来的


        // 字符串的遍历
        for (int i = 0; i < s6.length(); i++) {
            System.out.println(s6.charAt(i));
        }

        // 获取子串
        // 包头不包尾
        String phoneNumber = "13112349468";
        String start = phoneNumber.substring(0, 3);
        String end = phoneNumber.substring(7);


        // 字符串替换
        String talk = "你玩的真好，以后不要再玩了，TMD";
        String result = talk.replace("TMD", "***");


        // 比较字典序
        String s8 = "abc";
        String s9 = "abd";
        System.out.println(s8.compareTo(s9));
        
    }
}
