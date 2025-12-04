package com.isuru.service.impl;

import com.isuru.lottery.entity.LotteryDraw;
import com.isuru.lottery.entity.Ticket;
import com.isuru.service.WinningCalculatorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.Set;

@Service
public class WinningCalculatorServiceImpl implements WinningCalculatorService {

	@Value("${lottery.jackpot.amount:10000}")
	private BigDecimal jackpotAmount;

	private static final BigDecimal CORRECT_POSITION_PERCENTAGE = new BigDecimal("20");
	private static final BigDecimal WRONG_POSITION_PERCENTAGE = new BigDecimal("10");
	private static final BigDecimal LETTER_PERCENTAGE = new BigDecimal("10");
	private static final BigDecimal PERFECT_MATCH_PERCENTAGE = new BigDecimal("100");
	private static final BigDecimal HUNDRED = new BigDecimal("100");

	@Override
	public void calculateWinnings(LotteryDraw lotteryDraw, Ticket selectedTicket, int[] drawnDigits,
			String drawnLetter) {
		int[] selectedDigits = selectedTicket.getDigitsArray();
		String selectedLetter = selectedTicket.getLetter();

		// Calculate matching statistics
		int correctPositions = calculateCorrectPositions(selectedDigits, drawnDigits);
		int correctWrongPositions = calculateCorrectWrongPositions(selectedDigits, drawnDigits);
		boolean letterCorrect = isLetterCorrect(selectedLetter, drawnLetter);
		boolean perfectMatch = isPerfectMatch(selectedDigits, drawnDigits, selectedLetter, drawnLetter);

		// Set the statistics in the lottery draw
		lotteryDraw.setCorrectPositions(correctPositions);
		lotteryDraw.setCorrectWrongPositions(correctWrongPositions);
		lotteryDraw.setCorrectLetter(letterCorrect ? Short.valueOf("1") : Short.valueOf("0"));
		lotteryDraw.setIsPerfectMatch(perfectMatch ? Short.valueOf("1") : Short.valueOf("0"));
		lotteryDraw.setJackpotAmount(getJackpotAmount());

		// Calculate winning percentage and amount
		BigDecimal winningPercentage;
		BigDecimal amountWon;

		if (perfectMatch) {
			winningPercentage = PERFECT_MATCH_PERCENTAGE;
			amountWon = getJackpotAmount();
		} else {
			BigDecimal correctPositionAmount = CORRECT_POSITION_PERCENTAGE.multiply(new BigDecimal(correctPositions));
			BigDecimal wrongPositionAmount = WRONG_POSITION_PERCENTAGE.multiply(new BigDecimal(correctWrongPositions));
			BigDecimal letterAmount = letterCorrect ? LETTER_PERCENTAGE : BigDecimal.ZERO;

			winningPercentage = correctPositionAmount.add(wrongPositionAmount).add(letterAmount);
			amountWon = getJackpotAmount().multiply(winningPercentage).divide(HUNDRED, 2, RoundingMode.HALF_UP);
		}

		lotteryDraw.setWinningPercentage(winningPercentage);
		lotteryDraw.setAmountWon(amountWon);
	}

	@Override
	public BigDecimal getJackpotAmount() {
		return jackpotAmount;
	}

	@Override
	public int calculateCorrectPositions(int[] selectedDigits, int[] drawnDigits) {
		int correctPositions = 0;
		for (int i = 0; i < selectedDigits.length; i++) {
			if (selectedDigits[i] == drawnDigits[i]) {
				correctPositions++;
			}
		}
		return correctPositions;
	}

	@Override
	public int calculateCorrectWrongPositions(int[] selectedDigits, int[] drawnDigits) {
		Set<Integer> selectedSet = new HashSet<>();
		Set<Integer> drawnSet = new HashSet<>();

		// Add all digits to sets
		for (int digit : selectedDigits) {
			selectedSet.add(digit);
		}
		for (int digit : drawnDigits) {
			drawnSet.add(digit);
		}

		// Find intersection (common digits)
		Set<Integer> commonDigits = new HashSet<>(selectedSet);
		commonDigits.retainAll(drawnSet);

		// Subtract digits that are in correct positions
		int correctPositions = calculateCorrectPositions(selectedDigits, drawnDigits);

		return Math.max(0, commonDigits.size() - correctPositions);
	}

	@Override
	public boolean isLetterCorrect(String selectedLetter, String drawnLetter) {
		return selectedLetter != null && selectedLetter.equalsIgnoreCase(drawnLetter);
	}

	@Override
	public boolean isPerfectMatch(int[] selectedDigits, int[] drawnDigits, String selectedLetter, String drawnLetter) {
		// Check if all digits are in correct positions
		for (int i = 0; i < selectedDigits.length; i++) {
			if (selectedDigits[i] != drawnDigits[i]) {
				return false;
			}
		}

		// Check if letter matches
		return isLetterCorrect(selectedLetter, drawnLetter);
	}
}