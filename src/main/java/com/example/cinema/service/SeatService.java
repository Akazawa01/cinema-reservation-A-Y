package com.example.cinema.service;

import com.example.cinema.domain.Screening;
import com.example.cinema.domain.Seat;
import com.example.cinema.repository.ScreeningRepository;
import com.example.cinema.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SeatService {
    private final SeatRepository seatRepository;
    private final ScreeningRepository screeningRepository;

    public List<Seat> seatsForScreening(Long screeningId) {
        Screening screening = screeningRepository.findById(screeningId).orElseThrow();
        return seatRepository.findByScreenNameOrderByRowLabelAscSeatNumberAsc(screening.getScreenName());
    }
}
