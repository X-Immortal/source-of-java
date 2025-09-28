package com.search;

public class BlockSearch {
    // 索引表结构
    public static class IndexBlock {
        int max;     // 块内最大值
        int start;   // 块起始下标
        int end;     // 块结束下标

        public IndexBlock(int max, int start, int end) {
            this.max = max;
            this.start = start;
            this.end = end;
        }
    }

    // 分块查找
    public static int blockSearch(int[] arr, IndexBlock[] index, int target) {
        // 1. 确定目标块
        int blockIdx = -1;
        // 可用顺序查找，亦可用二分查找
        for (int i = 0; i < index.length; i++) {
            if (target <= index[i].max) {
                blockIdx = i;
                break;
            }
        }
        if (blockIdx == -1) return -1;

        // 2. 块内顺序查找
        for (int i = index[blockIdx].start; i <= index[blockIdx].end; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 9, 5,
                    12, 20, 18,
                    25, 30}; // 示例数据（块内无序，块间有序）
        IndexBlock[] index = {
            new IndexBlock(9, 0, 2),   // 第一块最大值为9
            new IndexBlock(20, 3, 5),  // 第二块最大值为20
            new IndexBlock(30, 6, 7)   // 第三块最大值为30
        };

        System.out.println(blockSearch(arr, index, 18)); // 输出4
    }
}