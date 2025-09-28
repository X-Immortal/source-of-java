package com.IO.ByteStream.CopyDirectory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyDirectoryDemo {
    public static void main(String[] args) {

    }

    public static void copyDirectory(File src, File dest) throws IOException {
        dest.mkdirs();
        for (File file : src.listFiles()) {
            if (file.isFile()) {
                FileInputStream fis = new FileInputStream(file);
                FileOutputStream fos = new FileOutputStream(new File(dest, file.getName()));
                byte[] bytes = new byte[1024];
                int len;
                while ((len = fis.read(bytes)) != -1) {
                    fos.write(bytes, 0, len);
                }
                fos.close();
                fis.close();
            } else {
                copyDirectory(file, new File(dest, file.getName()));
            }
        }
    }
}
