package com.IO.BufferedStream.BufferedByteStream;

import java.io.*;

// 带缓冲区的字节输入输出流
public class BufferedByteStringDemo {
    public static void main(String[] args) throws IOException {
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("16IOStream\\files\\ByteStream\\a.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("16IOStream\\files\\ByteStream\\b.txt"));
        int b;
        while ((b = bis.read()) != -1) {
            bos.write(b);
        }
        bos.close();
        bis.close();
    }
}
