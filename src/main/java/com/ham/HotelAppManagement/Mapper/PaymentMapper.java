package com.ham.HotelAppManagement.Mapper;

import com.ham.HotelAppManagement.Dto.PaymentRequestDto;
import com.ham.HotelAppManagement.Dto.PaymentResponseDto;
import com.ham.HotelAppManagement.Model.Booking;
import com.ham.HotelAppManagement.Model.Payment;

public class PaymentMapper {

    public static Payment toEntity(PaymentRequestDto dto, Booking booking) {
        return Payment.builder()
                .amount(dto.getAmount())
                .paymentDate(dto.getPaymentDate())
                .paymentMethod(dto.getPaymentMethod())
                .paymentStatus(dto.getPaymentStatus())
                .booking(booking)
                .build();
    }

    public static PaymentResponseDto toDto(Payment payment) {
        return PaymentResponseDto.builder()
                .id(payment.getId())
                .amount(payment.getAmount())
                .paymentDate(payment.getPaymentDate())
                .paymentMethod(payment.getPaymentMethod())
                .paymentStatus(payment.getPaymentStatus())
                .bookingId(payment.getBooking().getId())
                .build();
    }
}