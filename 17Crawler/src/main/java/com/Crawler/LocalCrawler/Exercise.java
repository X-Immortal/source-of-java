package com.Crawler.LocalCrawler;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Exercise {
    public static void main(String[] args) {
        String s = "来黑马程序员学习Java，" +
                "手机号:18512516758，18512508907或者联系邮箱:boniu@itcast.cn，" +
                "座机电话:01036517895，010-98951256邮箱:bozai@itcast.cn，" +
                "热线电话:400-618-9090 ，400-618-4000，4006184000，4006189090";
        String telephone = "(1[3-9]\\d{9})";
        String phone = "(0\\d{2,3}-?[1-9]\\d{4,9})";
        String email = "(\\w+@[\\w&&[^_]]{2,6}(\\.[a-zA-Z]{2,3}){1,2})";
        String hotPhone = "(400-?[1-9]\\d{2}-?[1-9]\\d{3})";
        Pattern pattern = Pattern.compile(telephone + "|" + phone + "|" + email + "|" + hotPhone);
        Matcher matcher = pattern.matcher(s);
        while(matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
