package com.Array;

public class Array {
    public static void main(String[] args) {
        // 在Java中，数组均存储在堆中
        // 数组名是引用，即C语言中的指针


        // 数组的定义和静态初始化
        int[] arr1 = new int[]{11, 12, 13, 14}; // Java样式定义，完整初始化式
        int arr2[] = {11, 12, 13, 14}; // c样式定义，简化初始化式
        // 最常用的形式:
        int[] arr3 = {11, 12, 13, 14};

        System.out.println(arr3); // [I@1eb44e46
        // 此处打印数组的地址
        // [: 表示当前是一个数组
        // I:表示数组里面的元素都是int类型
        // @: 间隔符号
        // 1eb44e46: 真正的地址，十六进制

        System.out.println(arr3.length);
        for (int i = 0; i < arr3.length; i++) {
            System.out.println(arr3[i]);
        }

        // 动态初始化
        // 只需指定长度，由虚拟机自动填充初始值
        // 整数: 0; 浮点数: 0.0; 字符: '/u0000'(空格)
        // 布尔: false; 引用: null
        int[] arr4 = new int[3];
        for (int i = 0; i < arr4.length; i++) {
            System.out.println(arr4[i]);
        }

        // System.out.println(arr4[5]);
        // Java中，索引越界会自动报错



        // 二维数组
        // 静态初始化
        int[][] arr5 = new int[][]{{1, 2, 3}, {4, 5, 6, 7, 8}}; // 完整初始化式
        int[][] arr6 = {
            {1, 2, 3},
            {4, 5, 6, 7, 8}
        }; // 简化初始化式
        // 动态初始化
        int[][] arr7 = new int[3][5];
        // 遍历
        for (int i = 0; i < arr6.length; i++) {
            for (int j = 0; j < arr6[i].length; j++) {
                System.out.println(arr6[i][j]);
            }
        }

        // 特殊情况
        int[][] arr8 = new int[2][]; // 默认值为null

    }
}