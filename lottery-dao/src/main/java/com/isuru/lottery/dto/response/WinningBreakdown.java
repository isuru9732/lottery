package com.isuru.lottery.dto.response;

import java.math.BigDecimal;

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
public class WinningBreakdown {
    private int correctPositions;
    private int correctWrongPositions;
    private Short correctLetter;
    private BigDecimal correctPositionAmount;
    private BigDecimal wrongPositionAmount;
    private BigDecimal letterAmount;
}
