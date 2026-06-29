package com.nym.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingDto {
    private Long id;
    private String bookingNo;
    private LocalDateTime bookingTime;
    private UserDto user;
    private String bookingStaus;
    private List<ShowSeatDto> showSeatDtolist;
    private PaymentDto bookingPayment;
    private ShowDto showDto;
    private Double totalAmount;

}
