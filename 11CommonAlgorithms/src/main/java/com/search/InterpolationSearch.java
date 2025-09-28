package com.search;

public class InterpolationSearch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int index = interpolationSearch(arr, 10);
        System.out.println(index);
    }

    // 插值查找
    public static int interpolationSearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            // 按照插值公式计算出中间位置(将二分查找的中点替换为比例分点)
            int mid = low + (((high - low) / (arr[high] - arr[low])) * (key - arr[low]));
            if (key == arr[mid]) {
                return mid;
            } else if (key < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }
}
