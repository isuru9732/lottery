package com.isuru.lottery.entity;

import jakarta.persistence.*;
import lombok.*;
import com.isuru.lottery.converter.BooleanConverter;

@Entity
@Table(name = "tickets")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticket_number", nullable = false, unique = true)
    private Integer ticketNumber;

    @Column(name = "digit1", nullable = false)
    private Integer digit1;

    @Column(name = "digit2", nullable = false)
    private Integer digit2;

    @Column(name = "digit3", nullable = false)
    private Integer digit3;

    @Column(name = "digit4", nullable = false)
    private Integer digit4;

    @Column(name = "letter", nullable = false, length = 1)
    private String letter;

    @Column(name = "is_available", nullable = false)
    @Builder.Default
    private Short isAvailable = 1;

    public String getSequence() {
        return String.format("%d %d %d %d %s", digit1, digit2, digit3, digit4, letter);
    }

    public int[] getDigitsArray() {
        return new int[]{digit1, digit2, digit3, digit4};
    }
}