package com.example.cinema.web;

import com.example.cinema.domain.MovieStatus;
import com.example.cinema.domain.ScreeningStatus;
import com.example.cinema.service.MovieService;
import com.example.cinema.repository.ScreeningRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.ZonedDateTime;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    private final MovieService movieService;
    private final ScreeningRepository screeningRepository;

    @GetMapping("/")
    public String index(@RequestParam(required = false) String q,
                        @RequestParam(required = false) MovieStatus status,
                        Model model) {
        model.addAttribute("movies", movieService.search(q, status));
        model.addAttribute("screenings", screeningRepository.findUpcoming(ZonedDateTime.now(), ScreeningStatus.SCHEDULED));
        model.addAttribute("query", q);
        model.addAttribute("status", status);
        return "index";
    }
}
