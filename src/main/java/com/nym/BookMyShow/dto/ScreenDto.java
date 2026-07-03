package com.nym.BookMyShow.dto;

import com.nym.BookMyShow.model.Seat;
import com.nym.BookMyShow.model.Show;
import com.nym.BookMyShow.model.Theater;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScreenDto {
    private Long id;
    private String name;
    private Integer totalSeats;
    private TheaterDto theater;
//    private List<ShowDto> shows;
//    private List<SeatDto> seats;
}
