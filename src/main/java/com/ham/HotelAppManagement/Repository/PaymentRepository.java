package com.ham.HotelAppManagement.Repository;

import com.ham.HotelAppManagement.Model.Booking;
import com.ham.HotelAppManagement.Model.Payment;
import com.ham.HotelAppManagement.Model.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByBooking(Booking booking);

    Optional<Payment> findByPaymentStatus(PaymentStatus paymentStatus);
}