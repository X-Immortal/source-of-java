package com.RegularExpression;

// 正则表达式
public class RegexDemo {
    public static void main(String[] args) {
        // 手机号码的正则表达式
        // 单独一个字符匹配它本身
        // []匹配一个字符，中间为规则，规则直接串联表示取并集
        // \\d表示数字
        // {}表示出现次数，包头包尾
        String regex1 = "1[3-9]\\d{9}";
        System.out.println("13112345678".matches(regex1));

        // 座机号码的正则表达式
        // ?表示出现0~1次
        String regex2 = "0\\d{2,3}-?[1-9]\\d{4,9}";
        System.out.println("020-2324242".matches(regex2));
        System.out.println("02122442".matches(regex2));
        System.out.println("027-42424".matches(regex2));
        System.out.println("0712-3242434".matches(regex2));

        // 邮箱的正则表达式
        // \\w表示单词(字母数字下划线)
        // \\.表示'.', 而.表示任意字符
        // +表示必须出现，不限次数
        // &&表示取交集  ^表示取补集
        // ()匹配一个字符串，其中内容为每个字符的规则
        String regex3 = "\\w+@[\\w&&[^_]]{2,6}(\\.[a-zA-Z]{2,3}){1,2}";
        System.out.println("3232323@qq.com".matches(regex3));
        System.out.println("zhangsan@itcast.cnn".matches(regex3));
        System.out.println("dlei0009@163.com".matches(regex3));
        System.out.println("dlei0009@pci.com.cn".matches(regex3));

        // 24小时的正则表达式(右键菜单选择any rule)
        // ^...$表示从头到尾进行匹配(Java默认)
        // |表示取并集
        String regex4 = "^(?:[01]\\d|2[0-3])(:[0-5]\\d){2}$";
        System.out.println("23:11:11".matches(regex4));

        // 用户名的正则表达式
        String regex5 = "\\w{4,16}";
        System.out.println("zhangsan".matches(regex5));
        System.out.println("$123".matches(regex5));

        // 身份证号码的正则表达式
        // (?i)表示忽略后面所有内容的大小写
        String regex6 = "[1-9]\\d{16}(\\d|(?i)x)";
        System.out.println("41080119930228457x".matches(regex6));
        System.out.println("510801197609022309".matches(regex6));
        System.out.println("15040119810705387X".matches(regex6));

        String regex7 = "[1-9]\\d{5}(19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[\\dXx]";
        System.out.println("41080119930228457x".matches(regex7));
        System.out.println("510801197609022309".matches(regex7));
        System.out.println("15040119810705387X".matches(regex7));
    }
}
