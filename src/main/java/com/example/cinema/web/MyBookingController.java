package com.example.cinema.web;

import com.example.cinema.domain.AppUser;
import com.example.cinema.service.BookingService;
import com.example.cinema.service.QrCodeService;
import com.example.cinema.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class MyBookingController {

    private final BookingService bookingService;
    private final UserService userService;
    private final QrCodeService qrCodeService;

    @GetMapping("/my/bookings")
    public String myBookings(Authentication authentication, Model model) {
        if (authentication == null) {
            throw new IllegalStateException("ログインが必要です。");
        }
        AppUser user = userService.getByEmail(authentication.getName());
        var bookings = bookingService.bookingsForUser(user.getId());
        Map<Long, String> qrImages = new LinkedHashMap<>();
        bookings.forEach(booking -> {
            if (booking.getQrCodeData() != null && !booking.getQrCodeData().isBlank()) {
                qrImages.put(booking.getId(), qrCodeService.generatePngBase64(booking.getQrCodeData()));
            }
        });
        model.addAttribute("bookings", bookings);
        model.addAttribute("qrImages", qrImages);
        model.addAttribute("user", user);
        return "my/bookings";
    }
}
