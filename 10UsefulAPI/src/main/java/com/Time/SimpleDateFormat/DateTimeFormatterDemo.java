package com.Time.SimpleDateFormat;


import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatterDemo {
    public static void main(String[] args) {
        ZonedDateTime time = Instant.now().atZone(ZoneId.of("Asia/Shanghai"));
        System.out.println(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss E a").format(time));
    }
}
