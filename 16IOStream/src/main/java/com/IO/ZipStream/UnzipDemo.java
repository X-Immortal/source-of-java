package com.IO.ZipStream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

// 只能识别.zip文件
public class UnzipDemo {
    public static void main(String[] args) throws IOException {
        // 压缩包路径
        File src = new File("16IOStream\\files\\ZipStream\\a.zip");
        // 解压到目标路径
        File dest = src.getParentFile();
        unzip(src, dest);
    }

    public static void unzip(File src, File dest) throws IOException {
        ZipInputStream zis = new ZipInputStream(new FileInputStream(src));
        ZipEntry entry;
        // 解压流会自动关闭条目，无需显式调用
        while ((entry = zis.getNextEntry()) != null) {
            if (entry.isDirectory()) {
                File file = new File(dest, entry.getName());
                file.mkdirs();
            } else {
                byte[] bytes = new byte[1024];
                FileOutputStream fos = new FileOutputStream(new File(dest, entry.getName()));
                while (zis.read(bytes) != -1) {
                    fos.write(bytes);
                }
                fos.close();
            }
        }
        zis.close();
    }
}
