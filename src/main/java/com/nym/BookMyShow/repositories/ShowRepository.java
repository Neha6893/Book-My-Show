package com.nym.BookMyShow.repositories;

import com.nym.BookMyShow.model.Booking;
import com.nym.BookMyShow.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long> {

    public List<Show> findByMovieId(Long movieId);

    public List<Show> findByScreenId(Long screenId);

    public List<Show> findByStartTimeBetween(LocalDateTime start,LocalDateTime end);

    public List<Show> findByMovie_IdAndScreen_Theater_City(Long movie_id,String city); //_=jpa;AND=sql


}
