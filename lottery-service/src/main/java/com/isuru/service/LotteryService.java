package com.isuru.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.isuru.lottery.dto.request.LotteryDrawRequest;
import com.isuru.lottery.dto.response.LotteryDrawResDto;
import com.isuru.lottery.dto.response.TicketResDto;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@Service
public interface LotteryService {

    List<TicketResDto> getAvailableTickets();

    LotteryDrawResDto createLotteryDraw(LotteryDrawRequest request, HttpServletRequest httpRequest);

    List<LotteryDrawResDto> getUserHistory(String mobileNumber);

    Page<LotteryDrawResDto> getUserHistoryPaginated(String mobileNumber, Pageable pageable);

    LotteryDrawResDto getLotteryDrawById(String lotteryId);

    void initializeTickets();
}