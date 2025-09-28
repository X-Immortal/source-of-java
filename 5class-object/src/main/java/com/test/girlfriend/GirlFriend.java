package com.test.girlfriend;

// Javabean类
public class GirlFriend {
    // 属性
    // private: 只能在本类中访问所修饰的成员
    private String name;
    private int age;
    private String gender;

    // 对于每一个private成员变量，都要提供set和get方法
    // set: 给成员变量赋值
    // get: 对外提供成员变量的值

    // public: 在所有类中都可以访问所修饰的成员
    // 此处name在方法内部定义，为局部变量
    // 上面的name在方法外部定义，为成员变量
    // 局部变量的声明会隐藏成员变量
    // 若要访问成员变量，需要使用this关键字
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age >= 18 && age <= 50){
            this.age = age;
        }else {
            System.out.println("非法参数");
        }
    }

    public int getAge() {
        return age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    // 行为
    public void sleep(){
        System.out.println("女朋友在睡觉");
    }

    public void eat(){
        System.out.println("女朋友在吃饭");
    }
}
