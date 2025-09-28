package com.RegularExpression;

public class ApplicationInString {
    public static void main(String[] args) {
        String s = "小诗诗dqwefqwfqwfwq12312小丹丹dqwefqwfqwfwq12312小惠惠";

        // 识别所有符合正则表达式的子串并全部替换
        // 底层为爬虫
        System.out.println(s.replaceAll("[\\w&&[^_]]+", "vs"));

        // 按正则表达式进行分割(正则表达式的匹配子串作为分隔符)
        String[] arr = s.split("[\\w&&[^_]]+");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        // \\num: 代表第num组已匹配的实际内容
        // ()为一组，组号以(为基准从左到右递增，从1开始
        String regex1 = "(.).+\\1";
        System.out.println("a 123 a".matches(regex1));
        System.out.println("b456b".matches(regex1));
        System.out.println("17891".matches(regex1));
        System.out.println("&abc&".matches(regex1));
        System.out.println("a123b".matches(regex1));

        String regex2 = "(.+).+\\1";
        System.out.println("abc123abc".matches(regex2));
        System.out.println("b456b".matches(regex2));
        System.out.println("123789123".matches(regex2));
        System.out.println("&!@abc&!@".matches(regex2));
        System.out.println("abc123abd".matches(regex2));

        String regex3 = "((.)\\2*).+\\1";
        System.out.println("aaa123aaa".matches(regex3));
        System.out.println("bbb456bbb".matches(regex3));
        System.out.println("111789111".matches(regex3));
        System.out.println("&&abc&&".matches(regex3));
        System.out.println("abc123abc".matches(regex3));

        // 去除重复字符，只保留一个
        String str = "我要学学编编编编程程程程程程";
        // $num: 在正则表达式外部使用第num组已匹配的实际内容
        // 即内部用\\, 外部用$
        System.out.println(str.replaceAll("(.)\\1*", "$1"));
        // 以上均为捕获分组

        // 非捕获分组: (?=) (?:) (?!)
        // 非捕获分组无组号
    }
}
