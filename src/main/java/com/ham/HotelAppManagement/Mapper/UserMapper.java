package com.ham.HotelAppManagement.Mapper;

import com.ham.HotelAppManagement.Dto.UserRequestDto;
import com.ham.HotelAppManagement.Dto.UserResponseDto;
import com.ham.HotelAppManagement.Model.User;

public class UserMapper {

    public static User toEntity(UserRequestDto dto) {
        return User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .phoneNumber(dto.getPhoneNumber())
                .build();
    }
    public static UserResponseDto toResponseDto(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .build();
    }
}