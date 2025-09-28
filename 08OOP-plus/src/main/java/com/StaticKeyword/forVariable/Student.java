package com.StaticKeyword.forVariable;

// static: 静态
// static成员随类的加载而加载，优先于对象出现在内存中
public class Student {
    private String name;
    private int age;
    private String gender;
    // 静态成员变量被该类的所有对象共享
    // 可通过类名调用，也可通过对象调用，一般用类名调用
    public static String teacherName;


    public Student() {
    }

    public Student(String name, int age, String gender, String teacherName) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.teacherName = teacherName;
    }

    /**
     * 获取
     * @return teacherName
     */
    public static String getTeacherName() {
        return teacherName;
    }

    /**
     * 设置
     * @param teacherName
     */
    public static void setTeacherName(String teacherName) {
        Student.teacherName = teacherName;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String toString() {
        return "Student{name = " + name + ", age = " + age + ", gender = " + gender + ", teacherName = " + teacherName + "}";
    }


    public void study(){
        System.out.println(this.name + "在学习");
    }

    public void show(){
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.gender);
        System.out.println(this.teacherName);
    }
}
