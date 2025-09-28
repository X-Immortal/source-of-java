package com.SystemAPI;

public class SystemDemo {
    public static void main(String[] args) {
        // 当前时间与标准时间之差
        // 标准时间: 1970.01.01 00:00(C语言的生日)
        // 换算成北京时间: 1970.01.01 08:00
        System.out.println(System.currentTimeMillis());
        // 拷贝数组
        // 效率较高，源码直接控制硬件
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = new int[5];
        System.arraycopy(arr1, 0, arr2, 0, arr1.length);
        System.exit(0);
    }
}
