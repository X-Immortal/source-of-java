package com.Protocol.UDP.GroupCast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;

public class ReceiveData {
    public static void main(String[] args) throws IOException {
        // 接收时必须绑定发送的指定端口
        MulticastSocket ms = new MulticastSocket(10000);

        // 将本机添加到组中
        InetAddress group = InetAddress.getByName("224.0.0.1");
        ms.joinGroup(group);

        // 接收数据包
        DatagramPacket dp = new DatagramPacket(new byte[1024], 1024);
        // 该方法是阻塞的，直到有数据包发送过来才会继续执行
        ms.receive(dp);

        // 解析数据包
        byte[] data = dp.getData();
        int len = dp.getLength();
        InetAddress address = dp.getAddress();
        int port = dp.getPort();

        System.out.println("接收到数据: " + new String(data, 0, len, StandardCharsets.UTF_8));
        System.out.println("该数据是从" + address + "这台电脑的" + port + "端口发送来的");

        // 关闭资源
        ms.close();
    }
}
