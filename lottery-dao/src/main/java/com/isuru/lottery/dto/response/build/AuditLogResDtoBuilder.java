package com.isuru.lottery.dto.response.build;

import com.isuru.lottery.common.builder.CreateResponseDtoBuilder;
import com.isuru.lottery.common.builder.ReadResponseDtoBuilder;
import com.isuru.lottery.common.builder.UpdateResponseDtoBuilder;
import com.isuru.lottery.dto.response.AuditLogResDto;
import com.isuru.lottery.entity.AuditLog;
import org.springframework.stereotype.Component;

@Component
public class AuditLogResDtoBuilder
        implements CreateResponseDtoBuilder<AuditLog, AuditLogResDto>,
                   UpdateResponseDtoBuilder<AuditLog, AuditLogResDto>,
                   ReadResponseDtoBuilder<AuditLog, AuditLogResDto> {

    @Override
    public AuditLogResDto buildCreateResponseDto(AuditLog entity) {
        return AuditLogResDto.builder()
                .id(entity.getId())
                .requestMethod(entity.getRequestMethod())
                .requestUrl(entity.getRequestUrl())
                .requestHeaders(entity.getRequestHeaders())
                .requestBody(entity.getRequestBody())
                .responseStatus(entity.getResponseStatus())
                .responseBody(entity.getResponseBody())
                .durationMs(entity.getDurationMs())
                .ipAddress(entity.getIpAddress())
                .userAgent(entity.getUserAgent())
                .userId(entity.getUserId())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    @Override
    public AuditLogResDto buildUpdateResponseDto(AuditLog entity) {
        return buildCreateResponseDto(entity);
    }

    @Override
    public AuditLogResDto buildReadResponseDto(AuditLog entity) {
        return buildCreateResponseDto(entity);
    }
}