package com.isuru.lottery.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponse {

    private Long id;
    private Integer ticketNumber;
    private String sequence;
    private Short isAvailable;
}