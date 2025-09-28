package com.BigIntegerAPI;

import java.math.BigInteger;
import java.util.Random;

// BigInteger为不可变对象
// BigInteger的底层存储: 将整数的二进制存储在一个连续的内存空间(int数组)
// 每32位构成数组的一个元素(最大限度压缩空间)
public class BigIntegerDemo {
    public static void main(String[] args) {
        // 获取一个0 ~ (2 ^ num - 1)的随机大整数
        System.out.println(new BigInteger(4, new Random()));

        // 获取指定的大整数
        System.out.println(new BigInteger("999999999999999999999999"));

        // 将指定进制的给定整数转为十进制大整数
        System.out.println(new BigInteger("100", 2)); // 4

        // 将long转为大整数
        // 该方法针对-16 ~ 16的数字进行了优化
        System.out.println(BigInteger.valueOf(100));


        BigInteger bd1 = BigInteger.valueOf(10);
        BigInteger bd2 = BigInteger.valueOf(5);

        // 加法
        System.out.println(bd1.add(bd2));
        // 减法
        System.out.println(bd1.subtract(bd2));
        // 乘法
        System.out.println(bd1.multiply(bd2));
        // 除法
        System.out.println(bd1.divide(bd2));

        // 获取商和余数
        BigInteger[] arr = bd1.divideAndRemainder(bd2);
        System.out.println(arr[0]); // 商
        System.out.println(arr[1]); // 余数

        // 已重写equals()
        System.out.println(bd1.equals(bd2));

        // 幂运算
        System.out.println(bd1.pow(2));

        // 获取最值，不创建新对象
        System.out.println(bd1.max(bd2));
        System.out.println(bd1.min(bd2));

        // 大整数转为int
        BigInteger bd3 = BigInteger.valueOf((long) Integer.MAX_VALUE + 1);
        System.out.println(bd3.intValue());
        // 大整数转为long
        System.out.println(bd3.longValue());
        // 大整数转为double
        System.out.println(bd3.doubleValue());
    }
}
