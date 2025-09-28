package com.GetClass;

public class GetClass {
    public static void main(String[] args) throws ClassNotFoundException {
        // 需写全类名
        // 最常用
        Class<?> clazz1 = Class.forName("com.GetClass.Student");

        // 一般当作参数进行传递
        Class<Student> clazz2 = Student.class;

        // 已有对象时才使用
        Student student = new Student();
        Class<?> clazz3 = student.getClass();

        System.out.println(clazz1 == clazz2 && clazz2 == clazz3);
    }
}
