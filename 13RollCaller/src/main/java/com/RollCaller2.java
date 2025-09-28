package com;

import java.util.*;

// 带概率的随机点名
public class RollCaller2 {
    public static void main(String[] args) {
        Random r = new Random();
        ArrayList<Integer> list = new ArrayList<>();
        // 70%男，30%女
        Collections.addAll(list, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0);
        int number = list.get(r.nextInt(list.size()));

        ArrayList<String> manList = new ArrayList<>();
        Collections.addAll(manList, "范闲", "范建", "范统", "杜子腾", "宋合泛", "侯笼藤", "朱益群", "朱穆朗玛峰");
        ArrayList<String> girlList = new ArrayList<>();
        Collections.addAll(girlList, "杜琦燕", "袁明媛", "李猜", "田蜜蜜");

        if(number == 1){
            System.out.println(manList.get(r.nextInt(manList.size())));
        }else {
            System.out.println(girlList.get(r.nextInt(girlList.size())));
        }
    }
}
