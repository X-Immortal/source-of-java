package com.IP;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPDemo {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress address1 = InetAddress.getByName("10.4.32.86");
        System.out.println(address1);
        InetAddress address2 = InetAddress.getByName("LAPTOP-S2KGVP4G");
        System.out.println(address2);

        System.out.println(address2.getHostName());
        System.out.println(address2.getHostAddress());
    }
}
