package com.GetField;

import java.lang.reflect.Field;

public class GetField {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
        // 获取字节码文件对象
        Class<?> clazz = Class.forName("com.GetField.Student");

        // 获取成员变量
        // 获取所有public成员变量
        for (Field field : clazz.getFields()) {
            System.out.println(field);
        }
        System.out.println();
        // 获取所有成员变量
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println(field);
        }
        System.out.println();
        // 获取单个成员变量
        Field gender = clazz.getField("gender");
        System.out.println(gender);
        Field name = clazz.getDeclaredField("name");
        System.out.println(name);
        System.out.println();

        // 获取权限修饰符
        System.out.println(name.getModifiers());
        System.out.println();

        // 获取成员变量名
        System.out.println(name.getName());
        System.out.println();

        // 获取数据类型
        System.out.println(name.getType());
        System.out.println();

        // 获取成员变量记录的值
        Student student = new Student("zhangsan", 23, "男");
        // 暴力反射: 临时取消权限校验
        name.setAccessible(true);
        System.out.println(name.get(student));
        System.out.println();

        // 修改成员变量的值
        name.set(student, "lisi");
        System.out.println(student);
    }
}
