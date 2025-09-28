package com.Crawler.WebCrawler;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ReUtil;
import cn.hutool.http.HttpUtil;
import java.util.*;

public class WebCrawlerTool {
    public static void main(String[] args) {
        String familyNameNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";
        String boyNameNet = "http://www.haoming8.cn/baobao/10881.html";
        String girlNameNet = "http://www.haoming8.cn/baobao/7641.html";

        List<String> familyNameData = ReUtil.findAll("([\\u4E00-\\u9FA5]{4})(?=，|。)", HttpUtil.get(familyNameNet), 1);
        List<String> boyNameData = ReUtil.findAll("([\\u4E00-\\u9FA5]{2})(?=、|。)", HttpUtil.get(boyNameNet), 1);
        List<String> girlNameData = ReUtil.findAll("([\\u4E00-\\u9FA5]{2} ){4}[\\u4E00-\\u9FA5]{2}", HttpUtil.get(girlNameNet), 0);

        ArrayList<String> familyNameSet = new ArrayList<>();
        for (String familyName : familyNameData) {
            for (int i = 0; i < familyName.length(); i++) {
                familyNameSet.add(familyName.charAt(i) + "");
            }
        }
        ArrayList<String> boyNameSet = new ArrayList<>(new HashSet<>(boyNameData));
        ArrayList<String> girlNameSet = new ArrayList<>();
        for (String girlName : girlNameData) {
            Collections.addAll(girlNameSet, girlName.split(" "));
        }

        ArrayList<String> names = WebCrawlerOwn.getName(familyNameSet, boyNameSet, girlNameSet, 100, 100);
        FileUtil.writeLines(names, "D:\\codes\\Java\\online_class\\17Crawler\\files\\Tool\\name.txt", "UTF-8");
    }

}
