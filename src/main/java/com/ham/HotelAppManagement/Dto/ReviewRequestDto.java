package com.ham.HotelAppManagement.Dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewRequestDto {

    private Integer rating;
    private String comment;
    private Long userId;
    private Long hotelId;
}