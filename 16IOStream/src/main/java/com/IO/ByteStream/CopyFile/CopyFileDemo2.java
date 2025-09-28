package com.IO.ByteStream.CopyFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileDemo2 {
    public static void main(String[] args) {
        // jdk7: try(创建对象; 创建对象)
        // 对于实现了AutoCloseable接口的类，以此种方式书写，可以自动释放资源，无需书写finally
        try(FileInputStream fis = new FileInputStream("16IOStream\\files\\ByteStream\\a.txt");
            FileOutputStream fos = new FileOutputStream("16IOStream\\files\\ByteStream\\b.txt")) {
            byte[] bytes = new byte[1024];
            int len;
            while ((len = fis.read(bytes)) != -1) {
                fos.write(bytes, 0, len);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
