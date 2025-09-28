package com.Time.Date;

import java.time.Instant;
import java.time.ZoneId;

public class InstantDemo {
    public static void main(String[] args) {
        System.out.println(Instant.now());
        System.out.println(Instant.ofEpochMilli(0L));
        System.out.println(Instant.ofEpochSecond(1L, 1000000000L));
        System.out.println(Instant.now().atZone(ZoneId.of("Asia/Shanghai")));

        Instant i1 = Instant.ofEpochMilli(0L);
        Instant i2 = Instant.ofEpochMilli(1000L);
        System.out.println(i1.isBefore(i2));
        
        Instant i3 = Instant.ofEpochMilli(3000L);
        System.out.println(i3.minusSeconds(1));
    }
}
