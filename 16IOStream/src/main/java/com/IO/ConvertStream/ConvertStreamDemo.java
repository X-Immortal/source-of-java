package com.IO.ConvertStream;

import java.io.*;
import java.nio.charset.Charset;

// 用于字节流和字符流的相互转换
public class ConvertStreamDemo {
    public static void main(String[] args) throws IOException {
        // 可指定编码方式
        InputStreamReader isr = new InputStreamReader(new FileInputStream("16IOStream\\files\\ConvertStream\\GBKFile.txt"), "GBK");
        int ch;
        while ((ch = isr.read()) != -1) {
            System.out.print((char) ch);
        }
        isr.close();

        // jdk11以后直接用字符输入流
        FileReader fr = new FileReader("16IOStream\\files\\ConvertStream\\GBKFile.txt", Charset.forName("GBK"));

        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream("16IOStream\\files\\ConvertStream\\b.txt"), "GBK");
        osw.write("你好你好");
        osw.close();

        // jdk11以后直接用字符输出流
        FileWriter fw = new FileWriter("16IOStream\\files\\ConvertStream\\b.txt", Charset.forName("GBK"));


    }
}
