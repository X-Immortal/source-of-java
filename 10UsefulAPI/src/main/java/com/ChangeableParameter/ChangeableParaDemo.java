package com.ChangeableParameter;

public class ChangeableParaDemo {
    public static void main(String[] args) {
        System.out.println(getSum(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
    }

    // 可变参数, 底层为一个数组
    public static int getSum(int...args){
        int sum = 0;
        for (int arg : args) {
            sum += arg;
        }
        return sum;
    }

    // 最多只能有一个可变参数，且必须置于末尾
//    public static int getSum(int a, int...args){
//        return 0;
//    }
}
