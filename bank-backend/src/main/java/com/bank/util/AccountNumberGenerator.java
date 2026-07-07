package com.bank.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class AccountNumberGenerator {

    private static final String PREFIX = "ACC";
    private static final int DIGIT_LENGTH = 10;
    private final SecureRandom random = new SecureRandom();

    public String generate() {
        long number = (long) (random.nextDouble() * Math.pow(10, DIGIT_LENGTH));
        return PREFIX + String.format("%0" + DIGIT_LENGTH + "d", number);
    }
}
