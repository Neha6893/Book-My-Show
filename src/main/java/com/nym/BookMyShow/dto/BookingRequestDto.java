package com.nym.BookMyShow.dto;

import com.nym.BookMyShow.model.Movie;
import com.nym.BookMyShow.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequestDto {
    private Long userId;
    private List<Long> seatIds;
    private Long showId;
    private String paymentMethod;


}
