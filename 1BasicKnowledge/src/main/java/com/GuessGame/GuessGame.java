package com.GuessGame;

import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        // TODO: 生成一个1-100之间的随机数，猜数字
        Random r = new Random();

        // 包头不包尾
        int number = r.nextInt(100) + 1; // 1 ~ 100
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("请输入你要猜的数字:");
            int guessNumber = sc.nextInt();

            if (guessNumber > number) {
                System.out.println("大了");
            }else if (guessNumber < number) {
                System.out.println("小了");
            }else {
                System.out.println("猜中了");
                break;
            }
        }

    }
}
