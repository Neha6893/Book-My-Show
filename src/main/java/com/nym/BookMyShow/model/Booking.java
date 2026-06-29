package com.nym.BookMyShow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(name = "booking_no",nullable = false)
    private String bookingNo;

    @Column(name = "booking_time",nullable = false)
    private LocalDateTime bookingTime;

    @Column(nullable = false)
    private String status; //CONFIRM,CANCEL,PENDING

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @OneToMany(mappedBy = "booking",cascade = CascadeType.ALL)
    private List<ShowSeat> showSeat;

    @Column(name = "amount")
    private Double totalAmount;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "payment_id")
    private Payment payment;

    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;


}
