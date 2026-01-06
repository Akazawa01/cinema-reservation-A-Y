package com.example.cinema.web;

import com.example.cinema.domain.AppUser;
import com.example.cinema.service.BookingService;
import com.example.cinema.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class MyBookingController {

    private final BookingService bookingService;
    private final UserService userService;

    @GetMapping("/my/bookings")
    public String myBookings(Authentication authentication, Model model) {
        if (authentication == null) {
            throw new IllegalStateException("ログインが必要です。");
        }
        AppUser user = userService.getByEmail(authentication.getName());
        model.addAttribute("bookings", bookingService.bookingsForUser(user.getId()));
        model.addAttribute("user", user);
        return "my/bookings";
    }
}
