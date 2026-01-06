package com.example.cinema.repository;

import com.example.cinema.domain.Movie;
import com.example.cinema.domain.MovieStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    @Query("""
            SELECT m FROM Movie m
            WHERE (:pattern IS NULL OR LOWER(m.title) LIKE :pattern)
              AND (:status IS NULL OR m.status = :status)
            ORDER BY m.createdAt DESC
            """)
    List<Movie> search(@Param("pattern") String pattern, @Param("status") MovieStatus status);
}
