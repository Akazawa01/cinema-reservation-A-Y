package com.example.cinema.repository;

import com.example.cinema.domain.Screening;
import com.example.cinema.domain.ScreeningStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.ZonedDateTime;
import java.util.List;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {
    @Query("""
            SELECT s FROM Screening s
            JOIN FETCH s.movie m
            WHERE (:status IS NULL OR s.status = :status)
              AND s.startAt >= :from
            ORDER BY s.startAt
            """)
    List<Screening> findUpcoming(@Param("from") ZonedDateTime from, @Param("status") ScreeningStatus status);
}
