package com.ham.HotelAppManagement.Dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelResponseDto {

    private Long id;
    private String name;
    private String location;
    private String description;
    private Double rating;
    private String contactNumber;
    private String email;
    private List<String> amenities;
}