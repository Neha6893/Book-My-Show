package com.nym.BookMyShow.repositories;

import com.nym.BookMyShow.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {

    public List<Booking> findByUserId(Long userId);

    public Optional<Booking> findByBookingNo(String bookingNumber);

    public List<Booking> findByShowId(Long id);
}
