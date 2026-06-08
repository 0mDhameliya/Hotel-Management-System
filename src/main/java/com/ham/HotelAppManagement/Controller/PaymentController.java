package com.ham.HotelAppManagement.Controller;

import com.ham.HotelAppManagement.Dto.PaymentRequestDto;
import com.ham.HotelAppManagement.Dto.PaymentResponseDto;
import com.ham.HotelAppManagement.Mapper.PaymentMapper;
import com.ham.HotelAppManagement.Model.Booking;
import com.ham.HotelAppManagement.Model.Payment;
import com.ham.HotelAppManagement.Service.BookingService;
import com.ham.HotelAppManagement.Service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final BookingService bookingService;

    @PostMapping
    public PaymentResponseDto createPayment(@RequestBody PaymentRequestDto dto) {

        Booking booking = bookingService.getBookingById(dto.getBookingId());

        Payment payment = Payment.builder()
                .amount(dto.getAmount())
                .paymentMethod(dto.getPaymentMethod())
                .paymentStatus(dto.getPaymentStatus())
                .paymentDate(LocalDateTime.now())
                .booking(booking)
                .build();

        return PaymentMapper.toDto(
                paymentService.createPayment(payment)
        );
    }
}