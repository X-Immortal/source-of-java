package com.Time.Calendar;

import java.time.LocalDate;

public class LocalDateDemo {
    public static void main(String[] args) {
        System.out.println(LocalDate.now());
        LocalDate ld = LocalDate.of(2023, 1, 1);
        System.out.println(ld);

        System.out.println(ld.getYear());
        System.out.println(ld.getMonth());
        System.out.println(ld.getMonth().getValue());
        System.out.println(ld.getMonthValue());

        System.out.println(ld.withYear(2000));
        System.out.println(ld.minusYears(1));
        System.out.println(ld.plusDays(1));
    }
}
