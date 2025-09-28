package com.OwnAnno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 元注解：用来标注其他注解
// 表示该注解只能用于方法上
@Target(ElementType.METHOD)
// 表示该注解在运行时保留(注解的生命周期)
@Retention(RetentionPolicy.RUNTIME)
public @interface MyAnno1 {
    // 属性的类型：基本数据类型、包装类、String、枚举、注解及它们的一维数组
    public String name() default "aaa";

    public int age();
}
