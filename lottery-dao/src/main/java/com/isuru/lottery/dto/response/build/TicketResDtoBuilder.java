package com.isuru.lottery.dto.response.build;

import com.isuru.lottery.common.builder.CreateResponseDtoBuilder;
import com.isuru.lottery.common.builder.ReadResponseDtoBuilder;
import com.isuru.lottery.common.builder.UpdateResponseDtoBuilder;
import com.isuru.lottery.dto.response.TicketResDto;
import com.isuru.lottery.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketResDtoBuilder
        implements CreateResponseDtoBuilder<Ticket, TicketResDto>,
                   UpdateResponseDtoBuilder<Ticket, TicketResDto>,
                   ReadResponseDtoBuilder<Ticket, TicketResDto> {

    @Override
    public TicketResDto buildCreateResponseDto(Ticket entity) {
        return TicketResDto.builder()
                .id(entity.getId())
                .ticketNumber(entity.getTicketNumber())
                .digit1(entity.getDigit1())
                .digit2(entity.getDigit2())
                .digit3(entity.getDigit3())
                .digit4(entity.getDigit4())
                .letter(entity.getLetter())
                .sequence(entity.getSequence())
                .isAvailable(entity.getIsAvailable())
                .build();
    }

    @Override
    public TicketResDto buildUpdateResponseDto(Ticket entity) {
        return buildCreateResponseDto(entity);
    }

    @Override
    public TicketResDto buildReadResponseDto(Ticket entity) {
        return buildCreateResponseDto(entity);
    }
}