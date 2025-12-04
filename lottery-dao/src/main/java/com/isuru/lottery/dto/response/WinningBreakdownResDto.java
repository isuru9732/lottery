package com.isuru.lottery.dto.response;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WinningBreakdownResDto {
    @JsonProperty("correct_positions")
    private Integer correctPositions;

    @JsonProperty("correct_wrong_positions")
    private Integer correctWrongPositions;

    @JsonProperty("correct_letter")
    private Short correctLetter;

    @JsonProperty("correct_position_amount")
    private BigDecimal correctPositionAmount;

    @JsonProperty("wrong_position_amount")
    private BigDecimal wrongPositionAmount;

    @JsonProperty("letter_amount")
    private BigDecimal letterAmount;
}
