package com.IO.ByteStream.CopyFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileDemo1 {
    public static void main(String[] args) {
        // 文件拷贝
        // 异常捕获的完整形态(原始版本)
        // 仅做了解，一般还是抛出异常
        FileOutputStream fos = null;
        FileInputStream fis = null;
        try {
            fis = new FileInputStream("16IOStream\\files\\ByteStream\\a.txt");
            fos = new FileOutputStream("16IOStream\\files\\ByteStream\\b.txt");
            byte[] bytes = new byte[1024];
            int len;
            while ((len = fis.read(bytes)) != -1) {
                fos.write(bytes, 0, len);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        // finally: 不论是否捕获都一定会执行的代码，一般用于释放资源
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
