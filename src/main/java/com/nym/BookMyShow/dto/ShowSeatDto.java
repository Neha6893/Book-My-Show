package com.nym.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowSeatDto {
    private Long id;
    private SeatDto seats;
    private String status;
    private Double price;

}
