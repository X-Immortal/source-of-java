package com;

import java.lang.reflect.Proxy;

// 创建一个代理
public class ProxyUtil {
    // 形参：被代理的对象
    // 返回值：代理对象
    public static Star createProxy(BigStar bigStar) {
        return (Star) Proxy.newProxyInstance(
                ProxyUtil.class.getClassLoader(), // 指定用于代理类的类加载器
                new Class[]{Star.class}, // 指定代理类需要实现的接口

                // 指定代理要做的事
                (proxy, method, args) -> {
                    if (method.getName().equals("sing")) {
                        System.out.println("准备话筒，收钱");
                    } else if (method.getName().equals("dance")) {
                        System.out.println("准备场地，收钱");
                    }

                    return method.invoke(bigStar, args);
                }
        );
    }
}
