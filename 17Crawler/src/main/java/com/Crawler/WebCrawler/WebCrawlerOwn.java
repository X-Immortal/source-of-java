package com.Crawler.WebCrawler;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.regex.*;

public class WebCrawlerOwn {
    public static void main(String[] args) throws IOException {
        String familyNameNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";
        String boyNameNet = "http://www.haoming8.cn/baobao/10881.html";
        String girlNameNet = "http://www.haoming8.cn/baobao/7641.html";

        ArrayList<String> familyNameData = webCrawler(familyNameNet, "([\\u4E00-\\u9FA5]{4})(?=，|。)", 1);
        ArrayList<String> boyNameData = webCrawler(boyNameNet, "([\\u4E00-\\u9FA5]{2})(?=、|。)", 1);
        ArrayList<String> girlNameData = webCrawler(girlNameNet, "([\\u4E00-\\u9FA5]{2} ){4}[\\u4E00-\\u9FA5]{2}", 0);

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

        ArrayList<String> names = getName(familyNameSet, boyNameSet, girlNameSet, 100, 100);

        BufferedWriter bw = new BufferedWriter(new FileWriter("17Crawler\\files\\Own\\name.txt"));
        for (String name : names) {
            bw.write(name);
            bw.newLine();
        }
        bw.close();
    }

    public static ArrayList<String> getName(ArrayList<String> familyNameSet, ArrayList<String> boyNameSet, ArrayList<String> girlNameSet, int boyNum, int girlNum) {
        Collections.shuffle(familyNameSet);
        Collections.shuffle(boyNameSet);
        Collections.shuffle(girlNameSet);
        ArrayList<String> result = new ArrayList<>();
        Random r = new Random();
        for (int i = 0; i < boyNum; i++) {
            result.add(familyNameSet.get(i) + boyNameSet.get(i) + "-男-" + (r.nextInt(10) + 18));
        }
        for (int i = 0; i < girlNum; i++) {
            result.add(familyNameSet.get(i) + girlNameSet.get(i) + "-女-" + (r.nextInt(10) + 18));
        }
        Collections.shuffle(result);
        return result;
    }

    public static ArrayList<String> webCrawler(String net, String regex, int group) throws IOException {
        StringBuilder sb = new StringBuilder();
        URL url = new URL(net);
        URLConnection conn = url.openConnection();
        InputStreamReader isr = new InputStreamReader(conn.getInputStream());
        char[] chars = new char[1024];
        int len;
        while ((len = isr.read(chars)) != -1) {
            sb.append(String.valueOf(chars, 0, len));
        }
        Matcher matcher = Pattern.compile(regex).matcher(sb.toString());
        ArrayList<String> list = new ArrayList<>();
        while (matcher.find()) {
            list.add(matcher.group(group));
        }
        return list;
    }

}
