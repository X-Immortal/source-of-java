package com;

public class ExceptionThrow {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        try {
            System.out.println(getMax(new int[0]));
        } catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
        }
        System.out.println("111");
    }

    // throws: 声明该方法可能抛出的异常
    // 编译时异常必须声明，运行时异常可省略
    public static int getMax (int[] arr)
            throws NullPointerException, ArrayIndexOutOfBoundsException
    {
        if (arr == null) {
            // throw: 抛出异常，交给方法的调用者处理，方法直接结束
            throw new NullPointerException();
        }
        if(arr.length == 0){
            throw new ArrayIndexOutOfBoundsException();
        }
        int max = arr[0];
        for (int i : arr) {
            max = Math.max(max, i);
        }
        return max;
    }
}
