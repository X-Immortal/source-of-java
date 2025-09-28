package com.RuntimeAPI;

import java.io.IOException;

// Runtime: 当前运行环境
public class RuntimeDemo {
    public static void main(String[] args) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        // 获取CPU线程数
        System.out.println(runtime.availableProcessors());
        // 虚拟机可获取总内存
        System.out.println(runtime.maxMemory() / 1024 / 1024);
        // 虚拟机已获取总内存
        System.out.println(runtime.totalMemory() / 1024 / 1024);
        // 虚拟机剩余内存
        System.out.println(runtime.freeMemory() / 1024 / 1024);
        // 调用cmd执行脚本
        runtime.exec("notepad");
        // shutdown: 关机
        // -s: 默认1min后关机
        // -s -t time(s): 指定时间后关机
        // -a: 取消关机
        // -r: 重启
        // System.exit(0); 的底层源码
        runtime.exit(0);
    }
}
