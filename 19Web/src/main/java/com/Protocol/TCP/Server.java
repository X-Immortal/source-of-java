package com.Protocol.TCP;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket ss = new ServerSocket(10086);

        // 监听客户端的连接
        Socket socket = ss.accept();

        // 获取输入流
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        // 读取数据
        String str;
        while ((str = br.readLine()) != null) {
            System.out.println(str);
        }

        br.close();
        // 断开连接
        socket.close();
        // 关闭服务器
        ss.close();
    }
}
