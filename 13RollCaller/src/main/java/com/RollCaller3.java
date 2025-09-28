package com;

import java.util.*;

// 循环多轮点名
public class RollCaller3 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "范闲", "范建", "范统", "杜子腾", "杜琦燕", "宋合泛", "侯笼藤", "朱益群", "朱穆朗玛峰", "袁明媛");
        ArrayList<String> list2 = new ArrayList<>();
        Random r = new Random();
        for (int i = 0; i < 10; i++) {
            System.out.println("=====第" + (i + 1) + "轮点名=====");
            int count = list1.size();
            for (int j = 0; j < count; j++) {
                String name = list1.remove(r.nextInt(list1.size()));
                System.out.println(name);
                list2.add(name);
            }
            list1.addAll(list2);
            list2.clear();
        }
    }
}
