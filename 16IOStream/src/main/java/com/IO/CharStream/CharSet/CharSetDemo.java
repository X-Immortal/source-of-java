package com.IO.CharStream.CharSet;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class CharSetDemo {
    public static void main(String[] args) throws UnsupportedEncodingException {
        // 编码
        // 默认使用Unicode字符集中的UTF-8编码方式进行编码
        byte[] bytes1 = "ai你哟".getBytes();
        System.out.println(Arrays.toString(bytes1));
        // 传入指定字符集编码方式(GBK)
        byte[] bytes2 = "ai你哟".getBytes("GBK");
        System.out.println(Arrays.toString(bytes2));

        // 解码
        // 默认使用UTF-8编码方式进行解码
        System.out.println(new String(bytes1));
        // 解码与编码的方式不一样，产生乱码
        System.out.println(new String(bytes1, "GBK"));
    }
}
