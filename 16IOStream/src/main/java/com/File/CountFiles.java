package com.File;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountFiles {
    public static void main(String[] args) {
        countFiles(new File("E:\\"))
                .forEach((k, v) -> System.out.println(k + ":" + v));
    }

    public static HashMap<String, Integer> countFiles(File dir) {
        HashMap<String, Integer> map = new HashMap<>();
        if(dir.listFiles() == null) {
            return map;
        }
        for (File file : dir.listFiles()) {
            if (file.isDirectory()) {
                map = (HashMap<String, Integer>) Stream.concat(map.entrySet().stream(),
                                countFiles(file).entrySet().stream())
                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, Integer::sum));
            } else {
                String[] arr = file.getName().split("\\.");
                if (arr.length == 1) {
                    map.put("file", map.getOrDefault("file", 0) + 1);
                } else {
                    map.put(arr[arr.length - 1], map.getOrDefault(arr[arr.length - 1], 0) + 1);
                }
            }
        }
        return map;
    }
}
