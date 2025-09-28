package com.Protocol.TCP;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Client {
    public static void main(String[] args) throws IOException {
        // 创建对象时会连接服务端，若连接不上则报错
        Socket socket = new Socket("127.0.0.1", 10086);

        // 获取输出流
        OutputStream os = socket.getOutputStream();
        // 写出数据
        os.write("你好".getBytes(StandardCharsets.UTF_8));
        // 写出结束标记
        socket.shutdownOutput();

        // 释放资源
        // io流可以不管，只要连接断开就会自动关闭
        os.close();
        socket.close();
    }
}
