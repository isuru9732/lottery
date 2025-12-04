package com.isuru.lottery.repository;

import com.isuru.lottery.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByTicketNumber(Integer ticketNumber);

    List<Ticket> findByIsAvailableTrue();

    @Query("SELECT t FROM Ticket t WHERE t.isAvailable = 1 ORDER BY t.ticketNumber")
    List<Ticket> findAvailableTicketsOrderByNumber();

    boolean existsByDigit1AndDigit2AndDigit3AndDigit4AndLetter(
            Integer digit1, Integer digit2, Integer digit3, Integer digit4, String letter);
}