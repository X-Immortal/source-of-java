package com.Protocol.UDP.ChatRoom;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class SendData {
    public static void main(String[] args) throws IOException {
        DatagramSocket ds = new DatagramSocket();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 本机IP
        InetAddress address = InetAddress.getByName("127.0.0.1");

        while (true) {
            String message = br.readLine();
            byte[] data = message.getBytes(StandardCharsets.UTF_8);
            DatagramPacket dp = new DatagramPacket(data, data.length, address, 10086);
            ds.send(dp);
            if (message.equals("886")) {
                break;
            }
        }

        br.close();
        ds.close();
    }
}
