package com.isuru.lottery.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketResDto {

    private Long id;

    @JsonProperty("ticket_number")
    private Integer ticketNumber;

    private Integer digit1;

    private Integer digit2;

    private Integer digit3;

    private Integer digit4;

    private String letter;

    private String sequence;

    @JsonProperty("is_available")
    private Short isAvailable;
}