package com;

public class ExceptionCatch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        try {
            System.out.println(arr[10]); // new ArrayIndexOutOfBoundsException()
            // try中产生异常后，剩下的代码不会执行
            System.out.println(2 / 0); // new ArithmeticException()
            // 若catch中的变量能接收产生的异常对象，则异常被捕获，执行catch中的代码
            // 若异常不能被捕获则交由虚拟机处理
            // 产生异常后，会按顺序尝试匹配下面的catch，因此可以针对不同的异常写多个catch
            // 父类必须写在子类下面，若先父再子则必被父类捕获
            // 若多个异常共用同一处理方式，也可以用如下格式
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            // 以默认方式打印异常信息，但不会终止程序
            e.printStackTrace();
        } catch (ArithmeticException e) {
            System.out.println("除数为0");
        } catch (Exception e) {
            System.out.println("其他异常");
        }
        // catch中的代码执行完会继续执行后面的代码
        System.out.println("111");
        // 打印到错误流，为红色字体
        System.err.println("111");
    }
}
