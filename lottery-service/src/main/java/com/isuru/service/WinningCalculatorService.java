package com.isuru.service;

import com.isuru.lottery.entity.LotteryDraw;
import com.isuru.lottery.entity.Ticket;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public interface WinningCalculatorService {

    void calculateWinnings(LotteryDraw lotteryDraw, Ticket selectedTicket, int[] drawnDigits, String drawnLetter);

    BigDecimal getJackpotAmount();

    int calculateCorrectPositions(int[] selectedDigits, int[] drawnDigits);

    int calculateCorrectWrongPositions(int[] selectedDigits, int[] drawnDigits);

    boolean isLetterCorrect(String selectedLetter, String drawnLetter);

    boolean isPerfectMatch(int[] selectedDigits, int[] drawnDigits, String selectedLetter, String drawnLetter);
}