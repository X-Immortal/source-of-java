package com.GetConstructor;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;

public class GetConstructor {
    public static void main(String[] args)
            throws ClassNotFoundException,
            NoSuchMethodException,
            InvocationTargetException,
            InstantiationException,
            IllegalAccessException {
        // 获取字节码文件的对象
        Class<?> clazz = Class.forName("com.GetClass.Student");

        // 获取构造方法
        // 获取所有public构造方法
        for (Constructor<?> con : clazz.getConstructors()) {
            System.out.println(con);
        }
        System.out.println();
        // 获取所有构造方法
        for (Constructor<?> con : clazz.getDeclaredConstructors()) {
            System.out.println(con);
        }
        System.out.println();
        // 获取单个构造方法
        System.out.println(clazz.getConstructor());
        System.out.println(clazz.getDeclaredConstructor(String.class));
        System.out.println(clazz.getDeclaredConstructor(int.class));
        Constructor<?> con = clazz.getDeclaredConstructor(String.class, int.class);
        System.out.println(con);
        System.out.println();

        // 获取权限修饰符
        System.out.println(con.getModifiers());
        System.out.println();

        // 获取形参
        Parameter[] parameters = con.getParameters();
        for (Parameter parameter : parameters) {
            System.out.println(parameter);
        }
        System.out.println();

        // 创建对象
        // 暴力反射: 临时取消权限校验
        con.setAccessible(true);
        Student student = (Student) con.newInstance("张三", 23);
        System.out.println(student);
    }
}
