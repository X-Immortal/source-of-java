package com.IO.BufferedStream.BufferedCharStream;

import java.io.*;

public class BufferedCharStreamDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("16IOStream\\files\\CharStream\\a.txt"));
        // 一次读取一行，但不把回车符读进去
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();

        // 追加模式应在基本流中指定
        BufferedWriter bw = new BufferedWriter(new FileWriter("16IOStream\\files\\CharStream\\b.txt", true));
        bw.write("你嘴角上扬的样子，百度搜索不到");
        // 跨平台的换行方法
        bw.newLine();
        bw.write("以后如果我结婚了，你一定要来哦，没有新娘我会很尴尬");
        bw.newLine();
        bw.close();
    }
}
