package com.nym.BookMyShow.dto;

import com.nym.BookMyShow.model.Screen;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeatDto {
    private Long id;
    private String seatNumber;
    private String seatType;        // GOLD,PLATINUM,SILVER;
    private Double basePrice;
}
