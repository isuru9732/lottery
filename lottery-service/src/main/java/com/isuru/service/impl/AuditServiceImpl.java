package com.isuru.service.impl;

import com.isuru.lottery.entity.AuditLog;
import com.isuru.lottery.repository.AuditLogRepository;
import com.isuru.service.AuditService;
import com.isuru.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Enumeration;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository auditLogRepository;
    private final UserService userService;

    @Override
    @Async
    public void logRequest(HttpServletRequest request, HttpServletResponse response,
                          String requestBody, String responseBody, long durationMs, Long userId) {
        try {
            AuditLog auditLog = createAuditLog(request, response, requestBody, responseBody, durationMs, userId);
            auditLogRepository.save(auditLog);
            log.debug("Audit log saved for request: {} {}", request.getMethod(), request.getRequestURI());
        } catch (Exception e) {
            log.error("Failed to save audit log", e);
        }
    }

    @Override
    public AuditLog createAuditLog(HttpServletRequest request, HttpServletResponse response,
                                  String requestBody, String responseBody, long durationMs, Long userId) {
        return AuditLog.builder()
                .requestMethod(request.getMethod())
                .requestUrl(getFullURL(request))
                .requestHeaders(extractHeaders(request))
                .requestBody(requestBody)
                .responseStatus(response.getStatus())
                .responseBody(responseBody)
                .durationMs(durationMs)
                .ipAddress(userService.extractIpAddress(request))
                .userAgent(userService.extractUserAgent(request))
                .userId(userId)
                .build();
    }

    private String getFullURL(HttpServletRequest request) {
        StringBuilder requestURL = new StringBuilder(request.getRequestURL().toString());
        String queryString = request.getQueryString();

        if (queryString == null) {
            return requestURL.toString();
        } else {
            return requestURL.append('?').append(queryString).toString();
        }
    }

    private String extractHeaders(HttpServletRequest request) {
        StringBuilder headers = new StringBuilder();
        Enumeration<String> headerNames = request.getHeaderNames();

        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String headerValue = request.getHeader(headerName);
            headers.append(headerName).append(": ").append(headerValue).append("\n");
        }

        return headers.toString();
    }
}