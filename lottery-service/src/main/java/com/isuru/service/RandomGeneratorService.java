package com.isuru.service;

import org.springframework.stereotype.Service;

@Service
public interface RandomGeneratorService {

    int[] generateRandomDigits();

    String generateRandomLetter();

    String generateLotteryId();

    boolean areDigitsUnique(int[] digits);
}