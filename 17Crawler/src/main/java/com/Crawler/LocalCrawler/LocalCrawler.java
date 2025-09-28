package com.Crawler.LocalCrawler;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LocalCrawler {
    public static void main(String[] args) {
        String str = "Java自从95年问世以来，经历了很多版本，目前企业中用的最多的是Java8和Java11，" +
                "因为这两个是长期支持版本，下一个长期支持版本是Java17，相信你在未来不久Java17也会逐渐登上历史舞台";

        // Pattern: 正则表达式
        Pattern pattern = Pattern.compile("Java\\d{0,2}");
        // Matcher: 文本匹配器
        Matcher matcher = pattern.matcher(str);

        // 从头开始寻找符合规则的子串，并返回布尔值
        // 在底层记录子串的始末索引
        while(matcher.find()) {
            // 根据find()记录的索引截取字符串
            System.out.println(matcher.group());
        }

    }
}
