package com.nym.BookMyShow.repositories;

import com.nym.BookMyShow.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {

    public List<Booking> findByUserId(Long UserId);

    public Optional<Booking> findByBookingNo(Long bookingNumber);

    public List<Booking> findByShowId(Long id);
}
