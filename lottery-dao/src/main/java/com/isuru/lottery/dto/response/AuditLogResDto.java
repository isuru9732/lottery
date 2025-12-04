package com.isuru.lottery.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLogResDto {

    private Long id;

    @JsonProperty("request_method")
    private String requestMethod;

    @JsonProperty("request_url")
    private String requestUrl;

    @JsonProperty("request_headers")
    private String requestHeaders;

    @JsonProperty("request_body")
    private String requestBody;

    @JsonProperty("response_status")
    private Integer responseStatus;

    @JsonProperty("response_body")
    private String responseBody;

    @JsonProperty("duration_ms")
    private Long durationMs;

    @JsonProperty("ip_address")
    private String ipAddress;

    @JsonProperty("user_agent")
    private String userAgent;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
}