package com.Protocol.UDP.GroupCast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;

public class SendData {
    public static void main(String[] args) throws IOException {
        MulticastSocket ms = new MulticastSocket();

        // 打包数据
        byte[] data = "你好".getBytes(StandardCharsets.UTF_8);
        // 组播地址: 224.0.0.0~239.255.255.255
        // 其中224.0.0.0~224.0.0.255为预留地址
        InetAddress address = InetAddress.getByName("224.0.0.1");
        int port = 10000;
        DatagramPacket dp = new DatagramPacket(data, data.length, address, port);

        // 发送数据
        ms.send(dp);

        // 关闭资源
        ms.close();
    }
}
