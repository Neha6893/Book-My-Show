package com.nym.BookMyShow.service;

import com.nym.BookMyShow.dto.MovieDto;
import com.nym.BookMyShow.dto.ShowDto;
import com.nym.BookMyShow.exception.ResourceNotFoundException;
import com.nym.BookMyShow.model.Movie;
import com.nym.BookMyShow.model.Screen;
import com.nym.BookMyShow.model.Show;
import com.nym.BookMyShow.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;


    public MovieDto createMovie(MovieDto movieDto){
        Movie movie = mapToMovie(movieDto);
        Movie saveMovie = movieRepository.save(movie);
        return mapToMovieDto(saveMovie);
    }

    public MovieDto getMovieById(Long id){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie Not Found "+id));
        return mapToMovieDto(movie);
    }

    public List<MovieDto> getAllMovies(){
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(this::mapToMovieDto)
                .collect(Collectors.toList());
    }

    public List<MovieDto> getMoviesByLanguage(String language){
        List<Movie> movies = movieRepository.findByLanguage(language);
        return movies.stream()
                .map(this::mapToMovieDto)
                .collect(Collectors.toList());
    }


    public List<MovieDto> getMoviesByGenre(String genre){
        List<Movie> movies = movieRepository.findByGenre(genre);
        return movies.stream()
                .map(this::mapToMovieDto)
                .collect(Collectors.toList());
    }


    public List<MovieDto> searchMovie(String title){
        List<Movie> movies = movieRepository.findByTitleContaining(title);
        return movies.stream()
                .map(this::mapToMovieDto)
                .collect(Collectors.toList());
    }

    public MovieDto updateMovie(Long id,MovieDto movieDto){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie Not Present "+id));
        movie.setId(movieDto.getId());
        movie.setDescription(movieDto.getDescription());
        movie.setGenre(movieDto.getGenre());
        movie.setLanguage(movieDto.getLanguage());
        movie.setTitle(movieDto.getTitle());
        movie.setReleaseDate(movieDto.getReleaseDate());
        movie.setPosterUrl(movieDto.getPosterUrl());
        movie.setDurationMins(movieDto.getDurationMins());

        Movie updatedMovie = movieRepository.save(movie);
        return  mapToMovieDto(updatedMovie);
    }


    public void deleteMovie(Long id){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie Not Present "+id));

        movieRepository.delete(movie);
    }
    public MovieDto mapToMovieDto(Movie movie){
        MovieDto movieDto =new MovieDto();
        movieDto.setId(movie.getId());
        movieDto.setDescription(movie.getDescription());
        movieDto.setGenre(movie.getGenre());
        movieDto.setLanguage(movie.getLanguage());
        movieDto.setTitle(movie.getTitle());
        movieDto.setReleaseDate(movie.getReleaseDate());
        movieDto.setPosterUrl(movie.getPosterUrl());
        movieDto.setDurationMins(movie.getDurationMins());
        return movieDto;
    }


    public Movie mapToMovie(MovieDto movieDto){
        Movie movie = new Movie();
        movie.setId(movieDto.getId());
        movie.setDescription(movieDto.getDescription());
        movie.setGenre(movieDto.getGenre());
        movie.setLanguage(movieDto.getLanguage());
        movie.setTitle(movieDto.getTitle());
        movie.setReleaseDate(movieDto.getReleaseDate());
        movie.setPosterUrl(movieDto.getPosterUrl());
        movie.setDurationMins(movieDto.getDurationMins());
        return movie;
    }


}
