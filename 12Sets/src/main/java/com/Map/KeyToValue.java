package com.Map;

import java.util.*;

public class KeyToValue {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("尹志平", "小龙女");
        map.put("郭靖", "穆念慈");
        map.put("欧阳克", "黄蓉");

        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key + "=" + map.get(key));
        }
    }
}
