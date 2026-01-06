package com.example.cinema.repository;

import com.example.cinema.domain.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {
    @Query("""
            SELECT bs FROM BookingSeat bs
            WHERE bs.booking.screening.id = :screeningId AND bs.seat.id IN :seatIds
            """)
    List<BookingSeat> findConflicts(@Param("screeningId") Long screeningId, @Param("seatIds") List<Long> seatIds);

    @Query("""
            SELECT bs.seat.id FROM BookingSeat bs
            WHERE bs.booking.screening.id = :screeningId
            """)
    List<Long> findReservedSeatIds(@Param("screeningId") Long screeningId);
}
