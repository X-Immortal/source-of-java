package com.Protocol.UDP.SingleCast;

import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class SendData {
    public static void main(String[] args) throws IOException {
        // 找快递公司
        // 创建对象时会绑定端口，空参则绑定随机端口，带参则绑定制定端口
        DatagramSocket ds = new DatagramSocket();

        // 打包数据
        byte[] data = "你好".getBytes(StandardCharsets.UTF_8);
        // 单播: 直接使用设备的IP地址
        InetAddress address = InetAddress.getByName("10.4.32.86");
        int port = 10086;
        DatagramPacket dp = new DatagramPacket(data, data.length, address, port);

        // 发送数据
        ds.send(dp);

        // 关闭资源
        ds.close();
    }
}
