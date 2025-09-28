package com.Crawler.LocalCrawler;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GreedyCrawler {
    public static void main(String[] args) {
        String s = "Java自从95年问世以来，abbbbbbbbbbbbaaaaaaaaaaaaaaaaaa" +
                "经历了很多版木，目前企业中用的最多的是]ava8和]ava11，因为这两个是长期支持版木。" +
                "下一个长期支持版本是Java17，相信在未来不久Java17也会逐渐登上历史舞台";

        // Java中默认为贪婪爬取
        String regex1 = "ab+";
        Pattern pattern1 = Pattern.compile(regex1);
        Matcher matcher1 = pattern1.matcher(s);
        while (matcher1.find()) {
            System.out.println(matcher1.group());
        }

        // 在表数量的符号后加上?即为非贪婪爬取
        String regex2 = "ab+?";
        Pattern pattern2 = Pattern.compile(regex2);
        Matcher matcher2 = pattern2.matcher(s);
        while (matcher2.find()) {
            System.out.println(matcher2.group());
        }
    }
}
