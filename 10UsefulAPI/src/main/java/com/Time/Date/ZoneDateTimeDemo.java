package com.Time.Date;

import java.time.*;

// 不可变类型
public class ZoneDateTimeDemo {
    public static void main(String[] args) {
        System.out.println(ZonedDateTime.now());
        System.out.println(ZonedDateTime.of(2023, 10, 1, 11, 12, 12, 0, ZoneId.of("Asia/Shanghai")));
        ZonedDateTime time = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneId.of("Asia/Shanghai"));
        System.out.println(time);
        System.out.println(time.withYear(2000));
        System.out.println(time.minusYears(1));
        System.out.println(time.plusYears(1));
    }
}
