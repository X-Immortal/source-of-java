package com.IO.PrintStream.PrintCharStream;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintCharStreamDemo {
    public static void main(String[] args) throws IOException {
        // 自动刷新需要手动开启
        PrintWriter pw = new PrintWriter(new FileWriter("16IOStream\\files\\PrintStream\\b.txt"), true);
        pw.println("今天你终于叫我名字了，虽然叫错了，但没关系，我马上改");
        pw.print("你好你好");
        pw.printf("%s爱上了%s", "阿珍", "阿强");
        pw.close();

        // System.out: 标准输出流，一个特殊的打印流，由虚拟机自动创建对象
        System.out.println("123");
        // 标准输出流不能关闭，关闭后无法再次打开
        System.out.close();
        System.out.println("你好你好");
    }
}
