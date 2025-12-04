package com.isuru.lottery.dto.response.build;

import com.isuru.lottery.common.builder.CreateResponseDtoBuilder;
import com.isuru.lottery.common.builder.ReadResponseDtoBuilder;
import com.isuru.lottery.common.builder.UpdateResponseDtoBuilder;
import com.isuru.lottery.dto.response.LotteryDrawResDto;
import com.isuru.lottery.dto.response.WinningBreakdownResDto;
import com.isuru.lottery.entity.LotteryDraw;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class LotteryDrawResDtoBuilder
        implements CreateResponseDtoBuilder<LotteryDraw, LotteryDrawResDto>,
                   UpdateResponseDtoBuilder<LotteryDraw, LotteryDrawResDto>,
                   ReadResponseDtoBuilder<LotteryDraw, LotteryDrawResDto> {

    private final UserResDtoBuilder userResDtoBuilder;
    private final TicketResDtoBuilder ticketResDtoBuilder;

    @Override
    public LotteryDrawResDto buildCreateResponseDto(LotteryDraw entity) {
        return buildLotteryDrawResponseDto(entity);
    }

    @Override
    public LotteryDrawResDto buildUpdateResponseDto(LotteryDraw entity) {
        return buildLotteryDrawResponseDto(entity);
    }

    @Override
    public LotteryDrawResDto buildReadResponseDto(LotteryDraw entity) {
        return buildLotteryDrawResponseDto(entity);
    }

    private LotteryDrawResDto buildLotteryDrawResponseDto(LotteryDraw entity) {
        // Calculate breakdown amounts for response based on entity's jackpot amount
        BigDecimal jackpotAmount = entity.getJackpotAmount();

        BigDecimal correctPositionAmount = jackpotAmount
                .multiply(new BigDecimal("20"))
                .multiply(new BigDecimal(entity.getCorrectPositions()))
                .divide(new BigDecimal("100"));

        BigDecimal wrongPositionAmount = jackpotAmount
                .multiply(new BigDecimal("10"))
                .multiply(new BigDecimal(entity.getCorrectWrongPositions()))
                .divide(new BigDecimal("100"));

        BigDecimal letterAmount = entity.getCorrectLetter().equals(Short.valueOf("1"))
                ? jackpotAmount
                    .multiply(new BigDecimal("10"))
                    .divide(new BigDecimal("100"))
                : BigDecimal.ZERO;

        WinningBreakdownResDto breakdown = WinningBreakdownResDto.builder()
                .correctPositions(entity.getCorrectPositions())
                .correctWrongPositions(entity.getCorrectWrongPositions())
                .correctLetter(entity.getCorrectLetter())
                .correctPositionAmount(correctPositionAmount)
                .wrongPositionAmount(wrongPositionAmount)
                .letterAmount(letterAmount)
                .build();

        return LotteryDrawResDto.builder()
                .id(entity.getId())
                .lotteryId(entity.getLotteryId())
                .userDetails(userResDtoBuilder.buildReadResponseDto(entity.getUser()))
                .selectedTicket(ticketResDtoBuilder.buildReadResponseDto(entity.getSelectedTicket()))
                .lotterySequence(entity.getSelectedSequence())
                .drawnSequence(entity.getDrawnSequence())
                .drawnDigit1(entity.getDrawnDigit1())
                .drawnDigit2(entity.getDrawnDigit2())
                .drawnDigit3(entity.getDrawnDigit3())
                .drawnDigit4(entity.getDrawnDigit4())
                .drawnLetter(entity.getDrawnLetter())
                .jackpotAmount(entity.getJackpotAmount())
                .winningPercentage(entity.getWinningPercentage())
                .amountWon(entity.getAmountWon())
                .correctPositions(entity.getCorrectPositions())
                .correctWrongPositions(entity.getCorrectWrongPositions())
                .correctLetter(entity.getCorrectLetter())
                .isPerfectMatch(entity.getIsPerfectMatch())
                .winningBreakdown(breakdown)
                .drawTime(entity.getCreatedAt())
                .build();
    }
}