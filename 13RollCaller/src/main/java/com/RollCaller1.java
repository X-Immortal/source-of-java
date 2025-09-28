package com;

import java.util.*;

// 普通随机点名
public class RollCaller1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "范闲", "范建", "范统", "杜子腾", "杜琦燕", "宋合泛", "侯笼藤", "朱益群", "朱穆朗玛峰", "袁明媛");
        System.out.println(list.get(new Random().nextInt(list.size())));

        Collections.shuffle(list);
        System.out.println(list.get(0));
    }
}
