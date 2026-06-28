package com.nym.BookMyShow.repositories;

import com.nym.BookMyShow.model.Payment;
import com.nym.BookMyShow.model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TheaterRepository extends JpaRepository<Theater,Long> {

    Optional<Theater> findByCity(String city);

}
