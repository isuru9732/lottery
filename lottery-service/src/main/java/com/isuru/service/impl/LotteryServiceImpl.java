package com.isuru.service.impl;

import com.isuru.lottery.dto.request.LotteryDrawRequest;
import com.isuru.lottery.dto.response.LotteryDrawResDto;
import com.isuru.lottery.dto.response.TicketResDto;
import com.isuru.lottery.dto.response.build.LotteryDrawResDtoBuilder;
import com.isuru.lottery.dto.response.build.TicketResDtoBuilder;
import com.isuru.lottery.entity.LotteryDraw;
import com.isuru.lottery.entity.Ticket;
import com.isuru.lottery.entity.User;
import com.isuru.lottery.repository.LotteryDrawRepository;
import com.isuru.lottery.repository.TicketRepository;
import com.isuru.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class LotteryServiceImpl implements LotteryService {

    private final TicketRepository ticketRepository;
    private final LotteryDrawRepository lotteryDrawRepository;
    private final UserService userService;
    private final RandomGeneratorService randomGeneratorService;
    private final WinningCalculatorService winningCalculatorService;
    private final TicketResDtoBuilder ticketResDtoBuilder;
    private final LotteryDrawResDtoBuilder lotteryDrawResDtoBuilder;

    private final SecureRandom random = new SecureRandom();

    @Override
    public List<TicketResDto> getAvailableTickets() {
        List<Ticket> availableTickets = ticketRepository.findAvailableTicketsOrderByNumber();
        return availableTickets.stream()
                .map(ticketResDtoBuilder::buildReadResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public LotteryDrawResDto createLotteryDraw(LotteryDrawRequest request, HttpServletRequest httpRequest) {
        log.info("Creating lottery draw for ticket number: {}, mobile: {}",
                request.getTicketNumber(), request.getMobileNumber());

        // Find the selected ticket
        Ticket selectedTicket = ticketRepository.findByTicketNumber(request.getTicketNumber())
                .orElseThrow(() -> new RuntimeException("Ticket not found: " + request.getTicketNumber()));

        if (selectedTicket.getIsAvailable().equals(Short.valueOf("0"))) {
            throw new RuntimeException("Ticket is not available: " + request.getTicketNumber());
        }

        // Extract user metadata
        String ipAddress = userService.extractIpAddress(httpRequest);
        String userAgent = userService.extractUserAgent(httpRequest);

        // Find or create user
        User user = userService.findOrCreateUser(request.getName(), request.getMobileNumber(), ipAddress, userAgent);

        // Generate random draw
        int[] drawnDigits = randomGeneratorService.generateRandomDigits();
        String drawnLetter = randomGeneratorService.generateRandomLetter();

        // Create lottery draw
        LotteryDraw lotteryDraw = LotteryDraw.builder()
                .lotteryId(randomGeneratorService.generateLotteryId())
                .user(user)
                .selectedTicket(selectedTicket)
                .drawnDigit1(drawnDigits[0])
                .drawnDigit2(drawnDigits[1])
                .drawnDigit3(drawnDigits[2])
                .drawnDigit4(drawnDigits[3])
                .drawnLetter(drawnLetter)
                .build();

        // Calculate winnings
        winningCalculatorService.calculateWinnings(lotteryDraw, selectedTicket, drawnDigits, drawnLetter);

        // Save lottery draw
        lotteryDraw = lotteryDrawRepository.save(lotteryDraw);

        log.info("Lottery draw created successfully: {}, winning percentage: {}%",
                lotteryDraw.getLotteryId(), lotteryDraw.getWinningPercentage());

        return lotteryDrawResDtoBuilder.buildCreateResponseDto(lotteryDraw);
    }

    @Override
    public List<LotteryDrawResDto> getUserHistory(String mobileNumber) {
        List<LotteryDraw> draws = lotteryDrawRepository.findByUserMobileNumberOrderByCreatedAtDesc(mobileNumber);
        return draws.stream()
                .map(lotteryDrawResDtoBuilder::buildReadResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<LotteryDrawResDto> getUserHistoryPaginated(String mobileNumber, Pageable pageable) {
        Page<LotteryDraw> drawsPage = lotteryDrawRepository.findByUserMobileNumberOrderByCreatedAtDesc(mobileNumber, pageable);
        return drawsPage.map(lotteryDrawResDtoBuilder::buildReadResponseDto);
    }

    @Override
    public LotteryDrawResDto getLotteryDrawById(String lotteryId) {
        LotteryDraw lotteryDraw = lotteryDrawRepository.findByLotteryId(lotteryId)
                .orElseThrow(() -> new RuntimeException("Lottery draw not found: " + lotteryId));
        return lotteryDrawResDtoBuilder.buildCreateResponseDto(lotteryDraw);
    }

    @Override
    @PostConstruct
    public void initializeTickets() {
        if (ticketRepository.count() == 0) {
            log.info("Initializing pre-populated tickets...");
            generatePrePopulatedTickets();
        }
    }

    private void generatePrePopulatedTickets() {
        String[] letters = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J",
                           "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T",
                           "U", "V", "W", "X", "Y", "Z"};

        for (int ticketNum = 1; ticketNum <= 10; ticketNum++) {
            int[] digits;
            String letter;

            // Ensure unique combination
            do {
                digits = randomGeneratorService.generateRandomDigits();
                letter = letters[random.nextInt(letters.length)];
            } while (ticketRepository.existsByDigit1AndDigit2AndDigit3AndDigit4AndLetter(
                    digits[0], digits[1], digits[2], digits[3], letter));

            Ticket ticket = Ticket.builder()
                    .ticketNumber(ticketNum)
                    .digit1(digits[0])
                    .digit2(digits[1])
                    .digit3(digits[2])
                    .digit4(digits[3])
                    .letter(letter)
                    .isAvailable(Short.valueOf("1"))
                    .build();

            ticketRepository.save(ticket);
            log.info("Created ticket {}: {}", ticketNum, ticket.getSequence());
        }
    }

}