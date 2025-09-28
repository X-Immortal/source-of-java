package com.MyJUnit;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

// 解析自定义注解，结合反射
public class MyAnnoDemo {
    public static void main(String[] args) throws ClassNotFoundException, InvocationTargetException, IllegalAccessException {
        Class<?> clazz = Class.forName("com.MyJUnit.MyTestDemo");
        MyTestDemo mtd = new MyTestDemo();
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            method.setAccessible(true);
            if (method.isAnnotationPresent(MyTest.class)) {
                method.invoke(mtd);
            }
        }
    }
}
