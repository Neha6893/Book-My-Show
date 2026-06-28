package com.nym.BookMyShow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transaction_id",nullable = false,unique = true)
    private String transactionId;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false,name = "payment_time")
    private LocalDateTime paymentTime;

    @Column(name = "payment_method",nullable = false)
    private String paymentMethod;

    @Column(nullable = false)
    private String status; //SUCCESS,FAILED,PENDING

    @OneToOne(mappedBy = "payment")
    private Booking booking;


}
