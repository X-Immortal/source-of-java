package com;

public class ExceptionDefault {
    public static void main(String[] args) {
        System.out.println("111");
        System.out.println(2 / 0); // ArithmeticException
        // 虚拟机默认处理方式: 把异常信息以红色字体打印在控制台，并在异常发生处终止程序
        System.out.println("222");
    }
}
