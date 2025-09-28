package com.Map;

import java.util.*;

public class EntryDemo {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("标枪选手", "马超");
        map.put("人物挂件", "明世隐");
        map.put("御龙骑士", "尹志平");

        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}
