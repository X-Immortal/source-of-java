package com.ArraysAPI;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysDemo {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // toString(): 将数组拼接成字符串
        System.out.println(Arrays.toString(arr));

        System.out.println(Arrays.binarySearch(arr, 5));
        // 元素不存在，返回 (-插入点)-1
        System.out.println(Arrays.binarySearch(arr, 11));

        int[] arr2 = Arrays.copyOf(arr, arr.length);
        System.out.println(Arrays.toString(arr2));

        // 包头不包尾
        int[] arr3 = Arrays.copyOfRange(arr, 2, 6);
        System.out.println(Arrays.toString(arr3));

        Arrays.fill(arr, 0);
        System.out.println(Arrays.toString(arr));

        int[] arr4 = {2, 3, 1, 5, 8, 7, 9, 6, 4, 10};
        // 默认升序
        Arrays.sort(arr4);
        System.out.println(Arrays.toString(arr4));

        Integer[] arr5 = {2, 3, 1, 5, 8, 7, 9, 6, 4, 10};
        // 自定义排序规则
        Arrays.sort(arr5, (o1, o2) -> o2 - o1);
        System.out.println(Arrays.toString(arr5));


    }
}
