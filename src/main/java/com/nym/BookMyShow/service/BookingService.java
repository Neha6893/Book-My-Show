package com.nym.BookMyShow.service;

import com.nym.BookMyShow.dto.*;
import com.nym.BookMyShow.exception.ResourceNotFoundException;
import com.nym.BookMyShow.exception.SeatNotAvailableException;
import com.nym.BookMyShow.model.*;
import com.nym.BookMyShow.repositories.BookingRepository;
import com.nym.BookMyShow.repositories.ShowRepository;
import com.nym.BookMyShow.repositories.ShowSeatRepository;
import com.nym.BookMyShow.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookingService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private ShowSeatRepository showSeatRepository;

    @Transactional          //to rollback all the process that happend due to some default in one operation //used to implement ACID property...
    public BookingDto createBooking(BookingRequestDto br) {
        User user = userRepository.findById(br.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        Show show = showRepository.findById(br.getShowId())
                .orElseThrow(() -> new ResourceNotFoundException("Show not found"));

        List<ShowSeat> requestedSeats = showSeatRepository.findAllById(br.getSeatIds());

        for (ShowSeat seat : requestedSeats) {
            if (!"AVAILABLE".equalsIgnoreCase(seat.getStatus())) {
                throw new SeatNotAvailableException("Seats " + seat.getSeat().getSeatNumber() + " are not available...!");
            }
            seat.setStatus("LOCKED");
        }
        showSeatRepository.saveAll(requestedSeats);
        Double totalAmount = requestedSeats.stream()
                .mapToDouble(ShowSeat::getPrice)
                .sum();


        //Payment
        Payment payment = new Payment();
        payment.setAmount(totalAmount);
        payment.setPaymentMethod(br.getPaymentMethod());
        payment.setStatus("SUCCESS");
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaymentTime(LocalDateTime.now());


        //Booking
        Booking booking = new Booking();
        booking.setBookingTime(LocalDateTime.now());
        booking.setShow(show);
        booking.setPayment(payment);
        booking.setShowSeat(requestedSeats);
        booking.setTotalAmount(totalAmount);
        booking.setUser(user);
        booking.setBookingNo(UUID.randomUUID().toString());
        booking.setStatus("CONFIRMED");

        Booking saveBooking = bookingRepository.save(booking);

        requestedSeats.forEach(seat -> {
            seat.setStatus("BOOKED");
            seat.setBooking(saveBooking);
        });

        showSeatRepository.saveAll(requestedSeats);

        return mapToBookingDto(booking,requestedSeats);
    }

    private BookingDto mapToBookingDto(Booking booking , List<ShowSeat> seats) {
        BookingDto bookingDto= new BookingDto();
        bookingDto.setBookingNo(booking.getBookingNo());
        bookingDto.setBookingTime( booking.getBookingTime());
        bookingDto.setBookingStaus(booking.getStatus());
        bookingDto.setTotalAmount(booking.getTotalAmount());

        UserDto user  = new UserDto ();
        user.setId(booking.getUser().getId());
        user.setEmail(booking.getUser().getEmail());
        user.setName(booking.getUser().getName());
        user.setPhoneNo(booking.getUser().getPhoneNo());
        bookingDto.setUser(user);

        ShowDto show = new ShowDto();
        show.setId(booking.getShow().getId());
        show.setStartTime(booking.getShow().getStartTime());
        show.setEndTime(booking.getShow().getEndTime());
        bookingDto.setShowDto(show);

        MovieDto movie = new MovieDto();
        movie.setDurationMins(booking.getShow().getMovie().getDurationMins());
        movie.setTitle(booking.getShow().getMovie().getTitle());
        movie.setGenre(booking.getShow().getMovie().getGenre());
        movie.setLanguage(booking.getShow().getMovie().getLanguage());
        movie.setReleaseDate(booking.getShow().getMovie().getReleaseDate());
        movie.setDescription(booking.getShow().getMovie().getDescription());
        movie.setPosterUrl(booking.getShow().getMovie().getPosterUrl());
        show.setMovie(movie);

        ScreenDto screen = new ScreenDto();
        screen.setId(booking.getShow().getScreen().getId());
        screen.setTotalSeats(booking.getShow().getScreen().getTotalSeats());

        TheaterDto theater = new TheaterDto();
        theater.setId(booking.getShow().getScreen().getTheater().getId());
        theater.setCity(booking.getShow().getScreen().getTheater().getCity());
        theater.setAddress(booking.getShow().getScreen().getTheater().getAddress());
        theater.setTotalScreen(booking.getShow().getScreen().getTheater().getScreen());

        screen.setTheater(theater);
        show.setScreenDto(screen);
        bookingDto.setShowDto(show);

        List<ShowSeatDto> showSeatDtos = seats.stream()
                .map((seat)->{
                    ShowSeatDto showSeatDto = new ShowSeatDto();
                    showSeatDto.setPrice(seat.getPrice());
                    showSeatDto.setId(seat.getId());
                    showSeatDto.setStatus(seat.getStatus());

                    SeatDto seatDto = new SeatDto();
                    seatDto.setId(seat.getSeat().getId());
                    seatDto.setSeatNumber(seat.getSeat().getSeatNumber());
                    seatDto.setSeatType(seat.getSeat().getSeatType());
                    seatDto.setBasePrice(seat.getSeat().getBasePrice());

                    showSeatDto.setSeat(seatDto);
                    return showSeatDto;
                }).collect(Collectors.toList());
        bookingDto.setShowSeatDtolist(showSeatDtos);

        if(booking.getPayment()!=null){
            PaymentDto payment = new PaymentDto();
            payment.setId( booking.getPayment().getId());
            payment.setAmount(booking.getPayment().getAmount());
            payment.setPaymentMethod(booking.getPayment().getPaymentMethod());
            payment.setPaymentTime(booking.getPayment().getPaymentTime());
            payment.setStatus(booking.getPayment().getStatus());
            payment.setTransactionId(booking.getPayment().getTransactionId());
            bookingDto.setBookingPayment(payment);
        }
        return bookingDto;
    }

    public BookingDto getBookingById(Long id){
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Booking Not Found!!"));

        List<ShowSeat> seats = showSeatRepository
                .findAll()
                .stream()
                .filter(seat->seat.getBooking()!=null && seat.getBooking().getId().equals(booking.getId()))
                .collect(Collectors.toList());
        BookingDto bookingDto = mapToBookingDto(booking,seats);

        return bookingDto;
    }

    public List<BookingDto> getBookingByUserId(Long id){

        List<Booking> bookings = bookingRepository.findByUserId(id);
        //returning list of booking from here ;returning list because user can done many bookings
        return bookings.stream()
                .map(booking->{
                    List<ShowSeat> showSeats = showSeatRepository.findAll()
                            .stream()
                            .filter(seat->seat.getBooking()!=null && seat.getBooking().getId().equals(booking.getId()))
                            .collect(Collectors.toList());
                    return mapToBookingDto(booking,showSeats);
                }).collect(Collectors.toList());
    }

    public BookingDto cancleBooking(Long id){
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Booking Not Found!!"));
        booking.setStatus("CANCEL");

        List<ShowSeat> seats = showSeatRepository
                .findAll()
                .stream()
                .filter(seat->seat.getBooking()!=null && seat.getBooking().getId().equals(booking.getId()))
                .collect(Collectors.toList());
        BookingDto bookingDto = mapToBookingDto(booking,seats);

        seats.forEach(seat-> {
            seat.setStatus("AVAILABLE");
            seat.setBooking(null);
        });

        if (booking.getPayment()!=null){
            booking.getPayment().setStatus("REFUNDED");
        }

        Booking updateBooking = bookingRepository.save(booking);
        showSeatRepository.saveAll(seats);


        return mapToBookingDto(updateBooking,seats);
    }


}
