package com;

public class Test {
    public static void main(String[] args) {
        Star proxy = ProxyUtil.createProxy(new BigStar("鸡哥"));

        String result = proxy.sing("只因你太美");
        System.out.println(result);

        proxy.dance();
    }
}
