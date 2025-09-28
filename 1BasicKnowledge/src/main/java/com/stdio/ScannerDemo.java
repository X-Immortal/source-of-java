package com.stdio;

// 1.导包，要写在主类前面
import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        // 2.创建对象
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an integer: ");
        // 3.接收数据
        // 变量i记录了键盘录入的数据
        int i = sc.nextInt();

        System.out.println(i);

        // 第一套体系：
        // nextInt(); 接收整数
        // nextDouble(); 接收浮点数
        // next(); 接收字符串
        // 排除空白符


        // 第二套体系:
        // nextLine(); 接收一行的字符串


    }
}
