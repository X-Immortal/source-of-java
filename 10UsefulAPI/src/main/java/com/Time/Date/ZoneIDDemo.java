package com.Time.Date;

import java.time.ZoneId;

public class ZoneIDDemo {
    public static void main(String[] args) {
        System.out.println(ZoneId.getAvailableZoneIds());
        System.out.println(ZoneId.getAvailableZoneIds().size());
        System.out.println(ZoneId.systemDefault());
        System.out.println(ZoneId.of("Asia/Pontianak"));
    }
}
