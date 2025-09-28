package com.Crawler.LocalCrawler;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConditionalCrawler {
    public static void main(String[] args) {
        String str = "Java自从95年问世以来，经历了很多版本，目前企业中用的最多的是Java8和Java11，" +
                "因为这两个是长期支持版本，下一个长期支持版本是Java17，相信你在未来不久Java17也会逐渐登上历史舞台";

        // ?: 占位符，代表前面的字符串
        // =: 后接要拼接的字符串，但不获取这些内容
        String regex1 = "Java(?=8|11|17)";
        Pattern pattern1 = Pattern.compile(regex1);
        Matcher matcher1 = pattern1.matcher(str);
        while(matcher1.find()) {
            System.out.println(matcher1.group());
        }

        // ':': 后接要拼接的字符串，并获取这些数据
        String regex2 = "Java(?:8|11|17)";
        Pattern pattern2 = Pattern.compile(regex2);
        Matcher matcher2 = pattern2.matcher(str);
        while(matcher2.find()) {
            System.out.println(matcher2.group());
        }

        // !: 后接要拼接的字符串的补集，表示排除这些情况
        String regex3 = "Java(?!8|11|17)";
        Pattern pattern3 = Pattern.compile(regex3);
        Matcher matcher3 = pattern3.matcher(str);
        while(matcher3.find()) {
            System.out.println(matcher3.group());
        }
    }
}
