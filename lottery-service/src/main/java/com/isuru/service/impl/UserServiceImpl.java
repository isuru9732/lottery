package com.isuru.service.impl;

import com.isuru.lottery.entity.User;
import com.isuru.lottery.repository.UserRepository;
import com.isuru.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.servlet.http.HttpServletRequest;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public User findOrCreateUser(String name, String mobileNumber, String ipAddress, String deviceAgent) {
        return userRepository.findByMobileNumber(mobileNumber)
                .map(existingUser -> {
                    // Update user info with latest data
                    existingUser.setName(name);
                    existingUser.setIpAddress(ipAddress);
                    existingUser.setDeviceAgent(deviceAgent);
                    return userRepository.save(existingUser);
                })
                .orElseGet(() -> {
                    User newUser = User.builder()
                            .name(name)
                            .mobileNumber(mobileNumber)
                            .ipAddress(ipAddress)
                            .deviceAgent(deviceAgent)
                            .build();
                    return userRepository.save(newUser);
                });
    }

    @Override
    public User findByMobileNumber(String mobileNumber) {
        return userRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new RuntimeException("User not found with mobile number: " + mobileNumber));
    }

    @Override
    public String extractIpAddress(HttpServletRequest request) {
        String clientIp = request.getHeader("X-Forwarded-For");
        if (clientIp == null || clientIp.isEmpty() || "unknown".equalsIgnoreCase(clientIp)) {
            clientIp = request.getHeader("X-Real-IP");
        }
        if (clientIp == null || clientIp.isEmpty() || "unknown".equalsIgnoreCase(clientIp)) {
            clientIp = request.getRemoteAddr();
        }

        // If X-Forwarded-For contains multiple IPs, take the first one
        if (clientIp != null && clientIp.contains(",")) {
            clientIp = clientIp.split(",")[0].trim();
        }

        return clientIp;
    }

    @Override
    public String extractUserAgent(HttpServletRequest request) {
        return request.getHeader("User-Agent");
    }
}