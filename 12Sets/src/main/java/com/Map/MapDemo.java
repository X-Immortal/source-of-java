package com.Map;

import java.util.*;

public class MapDemo {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        // 添加，返回原值(null)
        System.out.println(map.put("郭靖", "黄蓉"));
        System.out.println(map.put("韦小宝", "沐剑屏"));
        System.out.println(map.put("尹志平", "小龙女"));

        System.out.println(map);

        // 覆盖，返回原值
        System.out.println(map.put("韦小宝", "双儿"));
        System.out.println(map);

        System.out.println(map.remove("郭靖"));
        System.out.println(map);

        System.out.println(map.containsKey("郭靖"));
        System.out.println(map.containsKey("韦小宝"));

        System.out.println(map.containsValue("小龙女"));

        System.out.println(map.isEmpty());

        System.out.println(map.size());

        map.clear();
        System.out.println(map);

    }
}
