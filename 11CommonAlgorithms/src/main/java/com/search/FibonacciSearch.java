package com.search;

public class FibonacciSearch {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55};
        System.out.println(fibonacciSearch(arr, 55));
    }

    // 斐波那契查找
    public static int fibonacciSearch(int[] arr, int key) {
        // 生成斐波那契数列
        // 斐波那契数列的比例趋于黄金分割比
        int len1 = 0, len2 = 1, len = 1;
        while (len < arr.length) {
            len1 = len2;
            len2 = len;
            len = len1 + len2;
        }

        int min = -1;

        // 全为加减法，效率更高
        while (len > 1) {
            // 动态限制mid不超过原数组最大索引
            int mid = Math.min(min + len1, arr.length - 1);

            if (key < arr[mid]) { // 左半区
                len = len1;
                len2 -= len1;
                len1 = len - len2;
            } else if (key > arr[mid]) { // 右半区
                len = len2;
                len2 = len1;
                len1 = len - len2;
                min = mid;
            } else {
                return mid;
            }
        }
        // 退出循环时，len = 1，检查是否越界、该元素是否为key
        return min + 1 <= arr.length - 1 && arr[min + 1] == key ? min + 1 : -1;
    }

}
