package com.IO.CharStream.Writer;

import java.io.FileWriter;
import java.io.IOException;

// 写入时存在缓冲区
public class FileWriterDemo {
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("16IOStream\\files\\CharStream\\b.txt", true);
        fw.write(25105);
        fw.write("\n");
        // 将缓冲区的数据写入文件
        fw.flush();
        fw.write("你好威啊？？？\n");
        char[] chars = {'a', 'b', 'c', '我', '\n'};
        fw.write(chars);
        // 将缓冲区的数据写入文件并关闭流
        fw.close();
    }
}
