package com.isuru.lottery.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LotteryDrawResponse {

    private String lotteryId;
    private String lotterySequence;
    private String drawnSequence;
    private BigDecimal winningPercentage;
    private BigDecimal amountWon;
    private BigDecimal jackpotAmount;
    private boolean isPerfectMatch;
    private LocalDateTime drawTime;
    private String userName;
    private String mobileNumber;

    private WinningBreakdown winningBreakdown;
}