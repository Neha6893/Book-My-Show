package com.nym.BookMyShow.service;

import com.nym.BookMyShow.dto.TheaterDto;
import com.nym.BookMyShow.exception.ResourceNotFoundException;
import com.nym.BookMyShow.model.Theater;
import com.nym.BookMyShow.repositories.TheaterRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;

    public TheaterDto createTheater(TheaterDto theaterDto){
        Theater theater = mapToEntity(theaterDto);
        Theater savedtheater = theaterRepository.save(theater);

        return mapToDto(savedtheater);
    }

    public TheaterDto getTheaterDtoById(Long id){
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Theater Not Found!!!"));

        return mapToDto(theater);
    }

    public List<TheaterDto> getTheaterByCity(String city){
        List<Theater> theaters = theaterRepository.findByCity(city);

        return theaters.stream().map(theater -> {
            return mapToDto(theater);
        }).collect(Collectors.toList());
    }


    private Theater mapToEntity(TheaterDto theaterDto) {
        Theater theater =new Theater();
        theater.setId(theaterDto.getId());
        theater.setCity(theaterDto.getCity());
        theater.setName(theaterDto.getName());
        theater.setTotalScreen(theaterDto.getTotalScreen());
        theater.setAddress(theaterDto.getAddress());

        return theater;

    }
    private TheaterDto mapToDto(Theater theater) {
        TheaterDto theaterDto =new TheaterDto();
        theaterDto.setId(theater.getId());
        theaterDto.setCity(theater.getCity());
        theaterDto.setName(theater.getName());
        theaterDto.setTotalScreen(theater.getTotalScreen());
        theaterDto.setAddress(theater.getAddress());

        return theaterDto;
    }
}
