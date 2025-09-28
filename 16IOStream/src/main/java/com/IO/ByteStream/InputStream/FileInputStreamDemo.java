package com.IO.ByteStream.InputStream;

import java.io.FileInputStream;
import java.io.IOException;

public class FileInputStreamDemo {
    public static void main(String[] args) throws IOException {
        // 逐个读取
        FileInputStream fis = new FileInputStream("16IOStream\\files\\ByteStream\\a.txt");
        // 返回读取到的单个字符
        // 读取到文件末尾则返回-1
        System.out.println(fis.read());
        fis.close();

        // 循环读取
        fis = new FileInputStream("16IOStream\\files\\ByteStream\\a.txt");
        int data;
        while ((data = fis.read()) != -1) {
            System.out.print((char) data);
        }
        System.out.println();
        fis.close();

        // 批量读取
        fis = new FileInputStream("16IOStream\\files\\ByteStream\\a.txt");
        // 创建缓冲数组，长度一般为1024的整数倍
        // 每次读取会尽可能填满数组
        byte[] bytes = new byte[1024];
        // 返回读取到的数据长度
        int len = fis.read(bytes);
        System.out.println(len);
        System.out.println(new String(bytes, 0, len));
        fis.close();
    }
}
