package com.Collection.Set.TreeSet;

import java.util.TreeSet;

// 底层为红黑树，可排序
// 红黑树为一种二叉搜索树，可以自动排序、高效查询
public class TreeSetDemo {
    public static void main(String[] args)
    {
        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(4);
        ts.add(5);
        ts.add(1);
        ts.add(3);
        ts.add(2);

        System.out.println(ts);

        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 24);
        Student s3 = new Student("wangwu", 25);
        Student s4 = new Student("wangwu", 25);

        // 自定义类
        // 排序方式一: 实现Comparable接口(使用空参构造)
        TreeSet<Student> ts2 = new TreeSet<>();
        ts2.add(s3);
        ts2.add(s2);
        ts2.add(s1);
        ts2.add(s4);
        System.out.println(ts2);

        // 排序方式二: 比较器Comparator(lambda表达式)
        TreeSet<String> ts3 = new TreeSet<>(
                (o1, o2) ->
                        o1.length() == o2.length() ? o1.compareTo(o2) : o1.length() - o2.length());
        ts3.add("c");
        ts3.add("ab");
        ts3.add("df");
        ts3.add("qwer");
        System.out.println(ts3);
    }
}
