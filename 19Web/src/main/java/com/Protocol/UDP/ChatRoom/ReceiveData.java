package com.Protocol.UDP.ChatRoom;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ReceiveData {
    public static void main(String[] args) throws IOException {
        DatagramSocket ds = new DatagramSocket(10086);

        while (true) {
            byte[] data = new byte[1024];
            DatagramPacket dp = new DatagramPacket(data, data.length);
            ds.receive(dp);
            String message = new String(dp.getData(), 0, dp.getLength());
            System.out.println(message);
            if (message.equals("886")) {
                break;
            }
        }

        ds.close();
    }
}
