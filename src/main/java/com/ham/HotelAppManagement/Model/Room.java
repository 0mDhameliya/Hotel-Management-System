package com.ham.HotelAppManagement.Model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    private Double pricePerNight;

    @Enumerated(EnumType.STRING)
    private RoomAvailabilityStatus availabilityStatus;

    private Integer maxGuests;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;
}