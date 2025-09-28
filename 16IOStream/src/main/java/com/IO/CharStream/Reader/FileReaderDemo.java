package com.IO.CharStream.Reader;

import java.io.FileReader;
import java.io.IOException;

// 读取时存在缓冲区
public class FileReaderDemo {
    public static void main(String[] args) throws IOException {
        // 空参读取
        // 创建字符输入流
        FileReader fr = new FileReader("16IOStream\\files\\CharStream\\a.txt");
        // 读取数据
        // 默认读取方式: UTF-8
        int ch;
        while ((ch = fr.read()) != -1) {
            System.out.print((char) ch);
        }
        // 关闭流
        fr.close();

        System.out.println();

        // 批量读取
        // 创建字符输入流
        fr = new FileReader("16IOStream\\files\\CharStream\\a.txt");
        // 读取数据
        // 默认读取方式: UTF-8
        char[] chars = new char[1024];
        int len;
        while ((len = fr.read(chars)) != -1) {
            System.out.print(new String(chars, 0, len));
        }
        // 关闭流
        fr.close();
    }
}
