package com.isuru.lottery.dto.response.build;

import com.isuru.lottery.common.builder.CreateResponseDtoBuilder;
import com.isuru.lottery.common.builder.ReadResponseDtoBuilder;
import com.isuru.lottery.common.builder.UpdateResponseDtoBuilder;
import com.isuru.lottery.dto.response.UserResDto;
import com.isuru.lottery.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserResDtoBuilder
        implements CreateResponseDtoBuilder<User, UserResDto>,
                   UpdateResponseDtoBuilder<User, UserResDto>,
                   ReadResponseDtoBuilder<User, UserResDto> {

    @Override
    public UserResDto buildCreateResponseDto(User entity) {
        return UserResDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .mobileNumber(entity.getMobileNumber())
                .ipAddress(entity.getIpAddress())
                .deviceAgent(entity.getDeviceAgent())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    @Override
    public UserResDto buildUpdateResponseDto(User entity) {
        return buildCreateResponseDto(entity);
    }

    @Override
    public UserResDto buildReadResponseDto(User entity) {
        return buildCreateResponseDto(entity);
    }
}