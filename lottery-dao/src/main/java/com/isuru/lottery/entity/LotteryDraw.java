package com.isuru.lottery.entity;

import jakarta.persistence.*;
import lombok.*;
import com.isuru.lottery.converter.BooleanConverter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "lottery_draws")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LotteryDraw {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lottery_id", nullable = false, unique = true, length = 50)
    private String lotteryId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket selectedTicket;

    @Column(name = "drawn_digit1", nullable = false)
    private Integer drawnDigit1;

    @Column(name = "drawn_digit2", nullable = false)
    private Integer drawnDigit2;

    @Column(name = "drawn_digit3", nullable = false)
    private Integer drawnDigit3;

    @Column(name = "drawn_digit4", nullable = false)
    private Integer drawnDigit4;

    @Column(name = "drawn_letter", nullable = false, length = 1)
    private String drawnLetter;

    @Column(name = "jackpot_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal jackpotAmount;

    @Column(name = "winning_percentage", nullable = false, precision = 5, scale = 2)
    private BigDecimal winningPercentage;

    @Column(name = "amount_won", nullable = false, precision = 10, scale = 2)
    private BigDecimal amountWon;

    @Column(name = "correct_positions", nullable = false)
    @Builder.Default
    private Integer correctPositions = 0;

    @Column(name = "correct_wrong_positions", nullable = false)
    @Builder.Default
    private Integer correctWrongPositions = 0;

    @Column(name = "correct_letter", nullable = false)
    @Builder.Default
    private Short correctLetter = 0;

    @Column(name = "is_perfect_match", nullable = false)
    @Builder.Default
    private Short isPerfectMatch = 0;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public String getSelectedSequence() {
        return selectedTicket.getSequence();
    }

    public String getDrawnSequence() {
        return String.format("%d %d %d %d %s", drawnDigit1, drawnDigit2, drawnDigit3, drawnDigit4, drawnLetter);
    }

    public int[] getDrawnDigitsArray() {
        return new int[]{drawnDigit1, drawnDigit2, drawnDigit3, drawnDigit4};
    }
}