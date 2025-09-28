package com.Exercise;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        GirlFriend gf = new GirlFriend();
        Scanner sc = new Scanner(System.in);
        while (true){
            try {
                System.out.println("请输入你心仪的女朋友的名字");
                gf.setName(sc.next());
                System.out.println("请输入你心仪的女朋友的年龄");
                gf.setAge(Integer.parseInt(sc.next()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("年龄的格式有误，请输入数字");
            } catch (AgeOutOfBoundsException | NameFormatException e) {
                e.printStackTrace();
            }
        }
        System.out.println(gf);
    }
}
