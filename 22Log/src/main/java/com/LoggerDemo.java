package com;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;
import java.util.Scanner;

// 通过logback.xml配置文件来控制日志输出
public class LoggerDemo {
    public static final Logger LOGGER = LoggerFactory.getLogger("LoggerDemo.class");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String username = sc.nextLine();
        System.out.println("请输入密码");
        String password = sc.nextLine();

        if ("zhangsan".equals(username) && "123".equals(password)) {
            System.out.println("登录成功");
            LOGGER.info("用户于{}登录成功，用户名为{}密码为{}", new Date(), username, password);
        } else {
            System.out.println("登录失败");
            LOGGER.info("用户于{}登录失败，用户名为{}密码为{}", new Date(), username, password);
        }
    }
}
