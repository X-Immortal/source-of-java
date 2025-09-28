package com.MethodReference.ForMember;

import java.util.*;

public class ForMemberDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌", "周芷若", "赵敏", "张强", "张三丰");
        // 用对象引用成员方法
        list.stream()
                .filter(new StringOperation()::stringJudge)
                .forEach(System.out::println);
        System.out.println();

        // 用类名引用成员方法
        // 抽象方法的第一个形参是被引用方法的调用者
        // 被引用方法的形参要与抽象方法的其他形参保持一致
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "aaa", "bbb", "ccc", "ddd");
        list2.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }

    public void method() {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张无忌", "周芷若", "赵敏", "张强", "张三丰");
        list.stream()
                .filter(this::stringJudge) // super同理
                .forEach(System.out::println);
    }

    public boolean stringJudge(String s) {
        return s.startsWith("张") && s.length() == 3;
    }
}
