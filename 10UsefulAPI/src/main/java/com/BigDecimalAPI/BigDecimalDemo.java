package com.BigDecimalAPI;

import java.math.BigDecimal;
import java.math.RoundingMode;

// BigDecimal为不可变对象
// BigDecimal的底层存储: 将字符串形式的小数存储到字符数组中
public class BigDecimalDemo {
    public static void main(String[] args) {
        // 该构造方法不精确
        System.out.println(new BigDecimal(0.01));
        System.out.println(new BigDecimal(0.09));

        // 获取精确小数的方法
        System.out.println(new BigDecimal("0.01"));
        System.out.println(new BigDecimal("0.09"));
        // 该方法底层先将double转为String，避免了精度问题
        System.out.println(BigDecimal.valueOf(10.01));

        // 加法
        BigDecimal bd1 = BigDecimal.valueOf(10.0);
        BigDecimal bd2 = BigDecimal.valueOf(4.0);
        System.out.println(bd1.add(bd2));
        // 减法
        System.out.println(bd1.subtract(bd2));
        // 乘法
        System.out.println(bd1.multiply(bd2));
        // 除法
        System.out.println(bd1.divide(bd2));
        // 除不尽时，必须传入舍入模式
        // 第二个参数为保留位数, 第三个参数为舍入模式, 宏封装在RoundingMode中
        // HALF_UP: 四舍五入
        System.out.println(bd1.divide(BigDecimal.valueOf(3.0), 2, RoundingMode.HALF_UP));

    }
}
