package com.IO.ZipStream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ZipDemo {
    public static void main(String[] args) throws IOException {
        File src = new File("16IOStream\\files\\ZipStream\\aaa");
        File dest = new File(src.getParent(), src.getName() + ".zip");
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(dest));
        toZip(src, zos, src.getName());
        zos.close();
    }

    // name为从待压缩文件夹名到当前文件(夹)名的路径
    public static void toZip(File src, ZipOutputStream zos, String name) throws IOException {
        for (File file : src.listFiles()) {
            if (file.isFile()) {
                // 此处路径为压缩包中的文件路径
                // 压缩流路径用正斜杠
                ZipEntry entry = new ZipEntry(name + "/" + file.getName());
                // 开始一个条目
                zos.putNextEntry(entry);
                byte[] bytes = new byte[1024];
                FileInputStream fis = new FileInputStream(file);
                while (fis.read(bytes) != -1) {
                    zos.write(bytes);
                }
                fis.close();
                // 关闭该条目，必须显式调用
                zos.closeEntry();
            } else {
                // 此处路径为压缩包中的文件路径
                ZipEntry entry = new ZipEntry(name + "/" + file.getName() + "/");
                zos.putNextEntry(entry);
                zos.closeEntry();
                toZip(file, zos, name + "/" + file.getName());
            }
        }
    }
}
