package com.isuru.service;

import com.isuru.lottery.entity.AuditLog;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public interface AuditService {

    void logRequest(HttpServletRequest request, HttpServletResponse response,
                   String requestBody, String responseBody, long durationMs, Long userId);

    AuditLog createAuditLog(HttpServletRequest request, HttpServletResponse response,
                           String requestBody, String responseBody, long durationMs, Long userId);
}