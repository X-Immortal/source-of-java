package com.IO.ObjectStream;

import java.io.*;

// 用于将对象直接写入本地文件，或从本地文件直接读取对象
// 序列化的本地文件不可修改
// 当需要在同一个文件中序列化多个对象时，要把对象放到集合中，再序列化整个集合
public class ObjectStreamDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student stu = new Student("zhangsan", 23, "南京");
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("16IOStream\\files\\ObjectStream\\a.txt"));
        oos.writeObject(stu);
        oos.close();

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("16IOStream\\files\\ObjectStream\\a.txt"));
        Student stu2 = (Student) ois.readObject();
        System.out.println(stu2);
        ois.close();
    }
}
