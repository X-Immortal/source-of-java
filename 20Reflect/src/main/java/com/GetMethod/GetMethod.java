package com.GetMethod;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class GetMethod {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        // 获取字节码文件对象
        Class<?> clazz = Student.class;

        // 获取所有public成员方法(包含父类中所有公共方法)
        for (Method method : clazz.getMethods()) {
            System.out.println(method);
        }
        System.out.println();
        // 获取所有成员方法(只包含当前类)
        for (Method method : clazz.getDeclaredMethods()) {
            System.out.println(method);
        }
        System.out.println();
        // 获取单个成员方法
        Method eat = clazz.getDeclaredMethod("eat", String.class);
        System.out.println(eat);
        System.out.println();

        // 获取修饰符
        System.out.println(eat.getModifiers());
        System.out.println();

        // 获取方法名
        System.out.println(eat.getName());
        System.out.println();

        // 获取形参
        for (Parameter parameter : eat.getParameters()) {
            System.out.println(parameter);
        }
        System.out.println();

        // 获取方法抛出的异常
        for (Class<?> exceptionType : eat.getExceptionTypes()) {
            System.out.println(exceptionType);
        }
        System.out.println();

        // 调用方法
        Student student = new Student();
        eat.setAccessible(true);
        // 第一个参数为方法的调用者，后续参数为方法的参数
        String result = (String) eat.invoke(student, "汉堡包");
        System.out.println(result);
    }
}
