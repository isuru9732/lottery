package com.isuru.lottery.controller;

import com.isuru.lottery.common.dao.AppResponse;
import com.isuru.lottery.dto.request.LotteryDrawRequest;
import com.isuru.lottery.dto.response.LotteryDrawResDto;
import com.isuru.lottery.dto.response.TicketResDto;
import com.isuru.lottery.uri.LotteryURI;
import com.isuru.service.LotteryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping(LotteryURI.URI)
public class LotteryController {

	private LotteryService lotteryService;

	@GetMapping(LotteryURI.TICKETS)
	public AppResponse<List<TicketResDto>> getAvailableTickets(HttpServletResponse httpServletResponse) {
		try {
			List<TicketResDto> tickets = lotteryService.getAvailableTickets();
			return AppResponse.ok(tickets);
		} catch (Exception e) {
			log.error("Error getting available tickets", e);
			httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return AppResponse.error(null, "Error", "Failed to retrieve tickets", "LOT-001", e.getMessage());
		}
	}

	@PostMapping(LotteryURI.DRAW)
	public AppResponse<LotteryDrawResDto> createLotteryDraw(@Valid @RequestBody LotteryDrawRequest request,
			HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
		try {
			LotteryDrawResDto response = lotteryService.createLotteryDraw(request, httpServletRequest);
			return AppResponse.ok(response);
		} catch (RuntimeException e) {
			log.error("Error creating lottery draw: {}", e.getMessage());
			httpServletResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			return AppResponse.error(null, "Error", "Failed to create lottery draw", "LOT-002", e.getMessage());
		} catch (Exception e) {
			log.error("Unexpected error creating lottery draw", e);
			httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return AppResponse.error(null, "Error", "Unexpected error occurred", "LOT-003", e.getMessage());
		}
	}

	@GetMapping(LotteryURI.HISTORY)
	public AppResponse<List<LotteryDrawResDto>> getUserHistory(@RequestParam String mobileNumber,
			HttpServletResponse httpServletResponse) {
		try {
			List<LotteryDrawResDto> history = lotteryService.getUserHistory(mobileNumber);
			return AppResponse.ok(history);
		} catch (Exception e) {
			log.error("Error getting user history for mobile: {}", mobileNumber, e);
			httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return AppResponse.error(null, "Error", "Failed to retrieve user history", "LOT-004", e.getMessage());
		}
	}

	@GetMapping(LotteryURI.HISTORY + LotteryURI.PAGINATED)
	public AppResponse<List<LotteryDrawResDto>> getUserHistoryPaginated(@RequestParam String mobileNumber,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
			HttpServletResponse httpServletResponse) {
		try {
			Pageable pageable = PageRequest.of(page, size);
			Page<LotteryDrawResDto> historyPage = lotteryService.getUserHistoryPaginated(mobileNumber, pageable);

			return AppResponse.okList(historyPage.getContent(), historyPage.getSize(), historyPage.getNumber(),
					historyPage.getTotalElements());
		} catch (Exception e) {
			log.error("Error getting paginated user history for mobile: {}", mobileNumber, e);
			httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return AppResponse.error(null, "Error", "Failed to retrieve user history", "LOT-005", e.getMessage());
		}
	}

	@GetMapping(LotteryURI.DRAW + "/{lotteryId}")
	public AppResponse<LotteryDrawResDto> getLotteryDraw(@PathVariable String lotteryId,
			HttpServletResponse httpServletResponse) {
		try {
			LotteryDrawResDto response = lotteryService.getLotteryDrawById(lotteryId);
			return AppResponse.ok(response);
		} catch (RuntimeException e) {
			log.error("Lottery draw not found: {}", lotteryId);
			httpServletResponse.setStatus(HttpServletResponse.SC_NOT_FOUND);
			return AppResponse.error(null, "Error", "Lottery draw not found", "LOT-006", e.getMessage());
		} catch (Exception e) {
			log.error("Error getting lottery draw: {}", lotteryId, e);
			httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return AppResponse.error(null, "Error", "Failed to retrieve lottery draw", "LOT-007", e.getMessage());
		}
	}

	@GetMapping(LotteryURI.TEST)
	public AppResponse<String> test(HttpServletResponse httpServletResponse) {
		try {
			return AppResponse.ok("Lottery API is working!");
		} catch (Exception e) {
			httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return AppResponse.error(null, "Error", "Test failed", "LOT-TEST", e.getMessage());
		}
	}
}
