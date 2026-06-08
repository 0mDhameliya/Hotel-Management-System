package com.ham.HotelAppManagement.Dto;

import com.ham.HotelAppManagement.Model.PaymentMethod;
import com.ham.HotelAppManagement.Model.PaymentStatus;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponseDto {

    private Long id;
    private Double amount;
    private LocalDateTime paymentDate;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private Long bookingId;
}
