package com.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class VerificationCodeUtil {
    private VerificationCodeUtil() {}

    private static final ArrayList<Character> letters = new ArrayList<>(52);
    private static final Random r = new Random();

    static {
        for (char c = 'a'; c < 'z'; c++) {
            letters.add(c);
        }
        for (char c = 'A'; c < 'Z'; c++) {
            letters.add(c);
        }
    }

    public static String getCode(int numOfLetters, int numOfNumbers) {
        ArrayList<Character> code = new ArrayList<>(numOfLetters + numOfNumbers);
        for (int i = 0; i < numOfLetters; i++) {
            code.add(letters.get(r.nextInt(letters.size())));
        }
        for (int i = 0; i < numOfNumbers; i++) {
            code.add((char) (r.nextInt(10) + '0'));
        }
        Collections.shuffle(code);
        StringBuilder sb = new StringBuilder(numOfLetters + numOfNumbers);
        code.forEach(sb::append);
        return sb.toString();
    }
}
