package com.ham.HotelAppManagement.Dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponseDto {

    private Long id;
    private Integer rating;
    private String comment;
    private LocalDateTime reviewDate;
    private String userName;
    private String hotelName;
}
