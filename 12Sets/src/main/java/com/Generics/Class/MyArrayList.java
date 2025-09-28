package com.Generics.Class;

import java.util.Arrays;

// 不确定类型时可以定义泛型类
// 泛型只在编译时进行类型检查，编译后就消失了，这称为泛型擦除
// 泛型的出现是为了统一规定集合中的数据类型
public class MyArrayList<E> {
    Object[] obj = new Object[10];
    int size;

    // E: 不确定的数据类型
    // e: 形参
    public boolean add(E e) {
        obj[size++] = e;
        return true;
    }

    public E get(int index) {
        return (E) obj[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(obj);
    }
}
