package com.example.cinema.service;

import com.example.cinema.domain.Movie;
import com.example.cinema.domain.MovieStatus;
import com.example.cinema.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MovieService {
    private final MovieRepository movieRepository;

    public List<Movie> search(String keyword, MovieStatus status) {
        String pattern = null;
        if (keyword != null && !keyword.isBlank()) {
            pattern = "%" + keyword.toLowerCase() + "%";
        }
        return movieRepository.search(pattern, status);
    }

    public Movie get(Long id) {
        return movieRepository.findById(id).orElseThrow();
    }
}
