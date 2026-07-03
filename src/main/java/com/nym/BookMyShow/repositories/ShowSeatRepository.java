package com.nym.BookMyShow.repositories;

import com.nym.BookMyShow.model.Show;
import com.nym.BookMyShow.model.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {

        public List<ShowSeat> findByShowIdAndStatus(Long id,String status);
    
}
