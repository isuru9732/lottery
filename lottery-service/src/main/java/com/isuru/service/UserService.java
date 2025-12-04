package com.isuru.service;

import com.isuru.lottery.entity.User;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;

@Service
public interface UserService {

    User findOrCreateUser(String name, String mobileNumber, String ipAddress, String deviceAgent);

    User findByMobileNumber(String mobileNumber);

    String extractIpAddress(HttpServletRequest request);

    String extractUserAgent(HttpServletRequest request);
}