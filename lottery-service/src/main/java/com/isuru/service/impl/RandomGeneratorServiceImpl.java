package com.isuru.service.impl;

import com.isuru.service.RandomGeneratorService;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

@Service
public class RandomGeneratorServiceImpl implements RandomGeneratorService {

    private final SecureRandom random = new SecureRandom();
    private static final String LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int MIN_DIGIT = 0;
    private static final int MAX_DIGIT = 9;

    @Override
    public int[] generateRandomDigits() {
        Set<Integer> uniqueDigits = new HashSet<>();
        int[] digits = new int[4];

        for (int i = 0; i < 4; i++) {
            int digit;
            do {
                digit = random.nextInt(MAX_DIGIT - MIN_DIGIT + 1) + MIN_DIGIT;
            } while (uniqueDigits.contains(digit));

            uniqueDigits.add(digit);
            digits[i] = digit;
        }

        return digits;
    }

    @Override
    public String generateRandomLetter() {
        int index = random.nextInt(LETTERS.length());
        return String.valueOf(LETTERS.charAt(index));
    }

    @Override
    public String generateLotteryId() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        int randomSuffix = random.nextInt(9999);
        return String.format("LOT-%s-%04d", timestamp, randomSuffix);
    }

    @Override
    public boolean areDigitsUnique(int[] digits) {
        Set<Integer> uniqueDigits = new HashSet<>();
        for (int digit : digits) {
            if (!uniqueDigits.add(digit)) {
                return false;
            }
        }
        return true;
    }
}