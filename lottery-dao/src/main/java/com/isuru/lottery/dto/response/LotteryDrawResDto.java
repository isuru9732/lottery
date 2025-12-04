package com.isuru.lottery.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LotteryDrawResDto {

    private Long id;

    @JsonProperty("lottery_id")
    private String lotteryId;

    @JsonProperty("user_details")
    private UserResDto userDetails;

    @JsonProperty("selected_ticket")
    private TicketResDto selectedTicket;

    @JsonProperty("lottery_sequence")
    private String lotterySequence;

    @JsonProperty("drawn_sequence")
    private String drawnSequence;

    @JsonProperty("drawn_digit1")
    private Integer drawnDigit1;

    @JsonProperty("drawn_digit2")
    private Integer drawnDigit2;

    @JsonProperty("drawn_digit3")
    private Integer drawnDigit3;

    @JsonProperty("drawn_digit4")
    private Integer drawnDigit4;

    @JsonProperty("drawn_letter")
    private String drawnLetter;

    @JsonProperty("jackpot_amount")
    private BigDecimal jackpotAmount;

    @JsonProperty("winning_percentage")
    private BigDecimal winningPercentage;

    @JsonProperty("amount_won")
    private BigDecimal amountWon;

    @JsonProperty("correct_positions")
    private Integer correctPositions;

    @JsonProperty("correct_wrong_positions")
    private Integer correctWrongPositions;

    @JsonProperty("correct_letter")
    private Short correctLetter;

    @JsonProperty("is_perfect_match")
    private Short isPerfectMatch;

    @JsonProperty("winning_breakdown")
    private WinningBreakdownResDto winningBreakdown;

    @JsonProperty("draw_time")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime drawTime;
}