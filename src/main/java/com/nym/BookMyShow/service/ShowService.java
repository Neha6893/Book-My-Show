package com.nym.BookMyShow.service;


import com.nym.BookMyShow.dto.*;
import com.nym.BookMyShow.exception.ResourceNotFoundException;
import com.nym.BookMyShow.model.Movie;
import com.nym.BookMyShow.model.Screen;
import com.nym.BookMyShow.model.Show;
import com.nym.BookMyShow.model.ShowSeat;
import com.nym.BookMyShow.repositories.MovieRepository;
import com.nym.BookMyShow.repositories.ScreenRepository;
import com.nym.BookMyShow.repositories.ShowRepository;
import com.nym.BookMyShow.repositories.ShowSeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;
    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private ShowSeatRepository showSeatRepository;

    public ShowDto createShow(ShowDto showDto){
        Show show = new Show();
        show.setId(showDto.getId());

        Movie movie = movieRepository.findById(showDto.getMovie().getId())
                .orElseThrow(()->new ResourceNotFoundException("Movie Not Found!!!"));
        show.setMovie(movie);
        Screen screen = screenRepository.findById(showDto.getScreenDto().getId())
                .orElseThrow(()->new ResourceNotFoundException("Screen Not Found!!!"));

        show.setScreen(screen);
        show.setEndTime(showDto.getEndTime());
        show.setEndTime(showDto.getEndTime());
        Show updatedShow = showRepository.save(show);

        List<ShowSeat> availableSeats = showSeatRepository
                .findByShowIdAndStatus(updatedShow.getId(),"Available");

        return mapToDto(updatedShow,availableSeats);
    }


    public ShowDto getShowById(Long id){
        Show show = showRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Show Not Found!!!"));

        List<ShowSeat> availableSeats = showSeatRepository
                .findByShowIdAndStatus(show.getId(),"Available");

        return mapToDto(show,availableSeats);

    }


    public List<ShowDto> getAllShows(){
        return showRepository.findAll().stream().map(show -> {
            List<ShowSeat> availableSeats = showSeatRepository
                    .findByShowIdAndStatus(show.getId(), "AVAILABLE");
            return mapToDto(show,availableSeats);
        }).collect(Collectors.toList());
    }

    public List<ShowDto> getShowsByMovie(Long movieId){
        List<Show> shows = showRepository.findByMovieId(movieId);

               return shows.stream().map(show -> {
            List<ShowSeat> availableSeats = showSeatRepository
                    .findByShowIdAndStatus(show.getId(), "AVAILABLE");
            return mapToDto(show,availableSeats);
        }).collect(Collectors.toList());
    }

    public List<ShowDto> getShowsByMovieAndCity(Long movieId,String city){
        List<Show> shows = showRepository.findByMovie_IdAndScreen_Theater_City(movieId,city);

        return shows.stream().map(show -> {
            List<ShowSeat> availableSeats = showSeatRepository
                    .findByShowIdAndStatus(show.getId(), "AVAILABLE");
            return mapToDto(show,availableSeats);
        }).collect(Collectors.toList());
    }

    public List<ShowDto> getShowsByDateRange(LocalDateTime startDate,LocalDateTime endDate){
        List<Show> shows = showRepository.findByStartTimeBetween(startDate,endDate);

        return shows.stream().map(show -> {
            List<ShowSeat> availableSeats = showSeatRepository
                    .findByShowIdAndStatus(show.getId(), "AVAILABLE");
            return mapToDto(show,availableSeats);
        }).collect(Collectors.toList());
    }

    private ShowDto mapToDto(Show show,List<ShowSeat> availableSeat){
        ShowDto showDto = new ShowDto();
        showDto.setId(show.getId());
        showDto.setEndTime(show.getEndTime());
        showDto.setStartTime(show.getStartTime());
        showDto.setMovie(new MovieDto(
                show.getMovie().getId(),
                show.getMovie().getTitle(),
                show.getMovie().getDescription(),
                show.getMovie().getLanguage(),
                show.getMovie().getGenre(),
                show.getMovie().getDurationMins(),
                show.getMovie().getReleaseDate(),
                show.getMovie().getPosterUrl()
        ));
        TheaterDto theaterDto = new TheaterDto();

        theaterDto.setId(show.getScreen().getTheater().getId());
        theaterDto.setName(show.getScreen().getTheater().getName());
        theaterDto.setCity(show.getScreen().getTheater().getCity());
        theaterDto.setAddress(show.getScreen().getTheater().getAddress());
        theaterDto.setTotalScreen(show.getScreen().getTheater().getTotalScreen());

        showDto.setScreenDto(
                new ScreenDto(
                        show.getScreen().getId(),
                        show.getScreen().getName(),
                        show.getScreen().getTotalSeats(),
                        theaterDto
                ));

        List<ShowSeatDto> showSeatDtos = availableSeat.stream().map(showSeat -> {
            ShowSeatDto showSeatDto = new ShowSeatDto();
                showSeatDto.setId(showSeat.getId());
                showSeatDto.setPrice(showSeat.getPrice());
                showSeatDto.setStatus(showSeat.getStatus());

            SeatDto baseSeatDto = new SeatDto();
                baseSeatDto.setId(showSeat.getSeat().getId());
                baseSeatDto.setBasePrice(showSeat.getSeat().getBasePrice());
                baseSeatDto.setSeatNumber(showSeat.getSeat().getSeatNumber());
                baseSeatDto.setSeatType(showSeat.getSeat().getSeatType());
            showSeatDto.setSeat(baseSeatDto);
        }).collect(Collectors.toList());

        showDto.setAvailable(showSeatDtos);

        return showDto;
    }


}
