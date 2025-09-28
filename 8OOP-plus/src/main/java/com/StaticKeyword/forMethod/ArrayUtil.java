package com.StaticKeyword.forMethod;

// 非静态方法中隐含了this形参
// 调用非静态方法时，虚拟机自动把调用对象的引用赋值给this
// 在非静态方法中调用本类成员时，若无局部变量造成冲突，则认为是省略了前面的"this."
// 静态方法中无this，只能调用静态成员

// 工具类
public class ArrayUtil {
    // 私有化构造方法，防止其他类创建该类的对象
    private ArrayUtil() {};

    // 成员方法均为静态，方便调用
    public static String printArr(int[] arr){
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < arr.length; i++) {
            if(i == arr.length - 1){
                sb.append(arr[i]);
            }else{
                sb.append(arr[i]).append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }

    public static double getAverage(double[] arr){
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum / arr.length;
    }
}