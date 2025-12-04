package com.isuru.service.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.isuru.service.AuditService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class AuditLoggingAspect {

    private final AuditService auditService;
    private final ObjectMapper objectMapper;

    @Around("@within(org.springframework.web.bind.annotation.RestController)")
    public Object auditApiCalls(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return joinPoint.proceed();
        }

        HttpServletRequest request = attributes.getRequest();
        HttpServletResponse response = attributes.getResponse();

        String requestBody = "";
        String responseBody = "";
        Long userId = null;

        try {
            // Extract request body if available
            Object[] args = joinPoint.getArgs();
            for (Object arg : args) {
                if (arg != null && !(arg instanceof HttpServletRequest) && !(arg instanceof HttpServletResponse)) {
                    try {
                        requestBody = objectMapper.writeValueAsString(arg);
                        break;
                    } catch (Exception e) {
                        log.debug("Could not serialize request body", e);
                    }
                }
            }

            // Proceed with the actual method execution
            Object result = joinPoint.proceed();

            // Extract response body
            if (result != null) {
                try {
                    responseBody = objectMapper.writeValueAsString(result);
                } catch (Exception e) {
                    log.debug("Could not serialize response body", e);
                }
            }

            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            // Async audit logging
            auditService.logRequest(request, response, requestBody, responseBody, duration, userId);

            return result;

        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            // Log the error
            auditService.logRequest(request, response, requestBody,
                "Error: " + e.getMessage(), duration, userId);

            throw e;
        }
    }
}