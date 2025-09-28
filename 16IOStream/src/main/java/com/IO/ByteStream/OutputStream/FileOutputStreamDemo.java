package com.IO.ByteStream.OutputStream;

import java.io.FileOutputStream;
import java.io.IOException;

// 换行符:
// Windows: \r\n
// Linux: \n
// Mac: \r

// 用字节输出流将数据写入本地文件
public class FileOutputStreamDemo {
    public static void main(String[] args) throws IOException {
        // 若文件不存在则创建文件，但必须保证父级路径存在
        // 若文件已存在则默认覆盖文件(第二个参数默认false)
        // 第二个参数为true则为追加模式
        FileOutputStream fos = new FileOutputStream("16IOStream\\files\\ByteStream\\a.txt", true);
        fos.write(97);
        fos.write(98);
//        fos.write('\r');
        // 此处可省略回车符，Java底层会自动补全
        fos.write('\n');
        fos.write("abcde".getBytes());
//        fos.write('\r');
        fos.write('\n');
        // offset 起始位置(偏移量)
        fos.write("abcde".getBytes(), 1, 2);
        // 每次使用完流后都要关闭流
        fos.close();
    }
}
