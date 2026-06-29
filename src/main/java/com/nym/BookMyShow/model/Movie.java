package com.nym.BookMyShow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;
    private String language;
    private String genre;
    private Integer durationMins;
    private String releaseDate;
    @OneToMany(mappedBy = "movie",cascade = CascadeType.ALL)
    private List<Show> shows;
    private String posterUrl;
}