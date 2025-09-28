// 包名的书写规则: 公司域名的反写 + 包的作用
package com.Package.demo;

// import关键字: 导包
import com.Package.domain.Teacher;

public class Test {
    public static void main(String[] args) {
        // 使用同一个包中的类时，不需要导包
        Student student = new Student();

        // 使用java.lang包中的类时，不需要导包
        String str = "abc";

        // 使用其他包中的类时，需要使用全类名或导包
        // 全类名写法:
        // com.Package.domain.Teacher t1 = new com.Package.domain.Teacher();
        // 为了代码书写方便，采用导包
        Teacher teacher = new Teacher();

        // 同时使用两个包中的同名类时，需要用全类名
        com.Package.domain2.Teacher teacher1 = new com.Package.domain2.Teacher();
    }
}
