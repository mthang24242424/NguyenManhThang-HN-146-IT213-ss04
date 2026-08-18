package com.example.btth.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerName;
    private String location;
    private String roomType;
    private Integer numberOfPeople;
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private Double budget;
}
