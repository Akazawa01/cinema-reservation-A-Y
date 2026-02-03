package com.example.cinema.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 160)
    private String title;

    @Column(length = 1000)
    private String description;

    private Integer durationMinutes;
    private String rating;
    private String trailerUrl;

    @Column(length = 500)
    private String imageUrl;

    @ElementCollection
    @CollectionTable(name = "movie_tag", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "tag")
    private Set<String> tags;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovieStatus status = MovieStatus.NOW_SHOWING;

    private LocalDate releaseDate;

    @Column(nullable = false)
    private OffsetDateTime createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = OffsetDateTime.now();
    }
}
