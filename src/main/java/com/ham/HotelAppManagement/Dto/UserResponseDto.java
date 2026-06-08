package com.ham.HotelAppManagement.Dto;

import com.ham.HotelAppManagement.Model.Role;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private Role role;
}