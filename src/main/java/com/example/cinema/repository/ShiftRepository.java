package com.example.cinema.repository;

import com.example.cinema.domain.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface ShiftRepository extends JpaRepository<Shift, Long> {
    List<Shift> findAllByOrderByDateAscStartTimeAsc();
    List<Shift> findByDateBetweenOrderByDateAscStartTimeAsc(LocalDate startDate, LocalDate endDate);
    List<Shift> findByDateGreaterThanEqualOrderByDateAscStartTimeAsc(LocalDate startDate);
    List<Shift> findByDateLessThanEqualOrderByDateAscStartTimeAsc(LocalDate endDate);
    List<Shift> findByStaffIdOrderByDateAscStartTimeAsc(Long staffId);
    Optional<Shift> findByStaffIdAndDateAndStartTime(Long staffId, LocalDate date, LocalTime startTime);
}
