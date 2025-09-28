package com.IO.PrintStream.PrintByteStream;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.Charset;

// 打印流，以打印语句执行写出操作
// 字节打印流底层无缓冲区，打印方法会自动刷新
public class PrintByteStreamDemo {
    public static void main(String[] args) throws IOException {
        PrintStream ps = new PrintStream("16IOStream\\files\\PrintStream\\a.txt", Charset.forName("UTF-8"));
        ps.println(97);
        ps.print(true);
        ps.printf("%s 爱上了 %s", "阿珍", "阿强");
        ps.close();
    }
}
