package com;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ClassLoaderDemo {
    public static void main(String[] args) throws IOException {
        // 获取系统类加载器(应用程序类加载器)
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();

        // 获取平台类加载器
        ClassLoader platformClassLoader = systemClassLoader.getParent();

        // 获取启动类加载器
        ClassLoader bootstrapClassLoader = platformClassLoader.getParent();

        System.out.println(systemClassLoader);
        System.out.println(platformClassLoader);
        System.out.println(bootstrapClassLoader);


        // 利用类加载器去加载一个指定的文件
        // 相对路径，文件应放在resources目录下
        InputStream is = systemClassLoader.getResourceAsStream("prop.properties");
        Properties prop = new Properties();
        prop.load(is);
        System.out.println(prop);
        is.close();
    }
}
