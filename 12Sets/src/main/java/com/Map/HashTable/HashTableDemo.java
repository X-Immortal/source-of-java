package com.Map.HashTable;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

// Properties: 用于生成和读取配置文件，文件后缀默认为.properties
public class HashTableDemo {
    public static void main(String[] args) throws IOException {
        Properties prop = new Properties();

        // 键不能重复
        // 以下集合操作与HashMap相同
        prop.put("aaa", "111");
        prop.put("bbb", "222");
        prop.put("ccc", "333");
        prop.put("ddd", "444");

        FileOutputStream fos = new FileOutputStream("12Sets\\files\\a.properties");
        // comments: 注释
        // 需关联基本流
        prop.store(fos, "test");
        fos.close();

        FileInputStream fis = new FileInputStream("12Sets\\files\\a.properties");
        prop.load(fis);
        fis.close();
        System.out.println(prop);
    }
}
