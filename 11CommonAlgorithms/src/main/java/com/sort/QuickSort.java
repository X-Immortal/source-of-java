package com.sort;

import java.util.Random;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = new int[1000000];

        Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt();
        }

        long start = System.currentTimeMillis();
        quickSort(arr, 0, arr.length - 1);
        long end = System.currentTimeMillis();

        System.out.println(end - start);
    }

    public static void quickSort(int[] arr, int start, int end) {
        // 递归退出条件
        if (start >= end) {
            return;
        }

        // 以数组中第一个元素作为基准值
        int pivot = arr[start];
        int left = start, right = end;

        // 比基准数小的元素都放到左边，比基准数大的都放到右边
        // 选择最左边的元素为基准值时，应先移动右指针
        while (left < right) {
            // 挖坑填数法，减少赋值次数
            while (left < right && arr[right] >= pivot) {
                right--;
            }
            arr[left] = arr[right];

            while (left < right && arr[left] <= pivot) {
                left++;
            }
            arr[right] = arr[left];
        }
        // left == right
        arr[left] = pivot;

        quickSort(arr, start, left - 1);
        quickSort(arr, left + 1, end);
    }

}
