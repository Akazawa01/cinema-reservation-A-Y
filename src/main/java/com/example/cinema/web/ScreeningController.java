package com.example.cinema.web;

import com.example.cinema.domain.ConcessionOrder;
import com.example.cinema.repository.BookingSeatRepository;
import com.example.cinema.service.BookingService;
import com.example.cinema.service.SeatService;
import com.example.cinema.repository.ScreeningRepository;
import com.example.cinema.service.QrCodeService;
import com.example.cinema.web.dto.BookingRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ScreeningController {
    private final ScreeningRepository screeningRepository;
    private final SeatService seatService;
    private final BookingService bookingService;
    private final BookingSeatRepository bookingSeatRepository;
    private final QrCodeService qrCodeService;

    @GetMapping("/screenings/{id}")
    public String seatSelection(@PathVariable Long id, Model model) {
        var screening = screeningRepository.findById(id).orElseThrow();
        var seats = seatService.seatsForScreening(id);
        Map<String, List<com.example.cinema.domain.Seat>> seatRows = new LinkedHashMap<>();
        seats.forEach(seat -> seatRows.computeIfAbsent(seat.getRowLabel(), k -> new ArrayList<>()).add(seat));

        model.addAttribute("screening", screening);
        model.addAttribute("seatRows", seatRows);
        model.addAttribute("reservedSeatIds", bookingSeatRepository.findReservedSeatIds(id));
        model.addAttribute("bookingRequest", new BookingRequest());
        return "screening";
    }

    @PostMapping("/bookings")
    public String book(@Valid @ModelAttribute("bookingRequest") BookingRequest request,
                       BindingResult bindingResult,
                       Authentication authentication,
                       Model model) {
        if (authentication == null) {
            return "redirect:/login";
        }
        if (bindingResult.hasErrors()) {
            return renderScreeningWithError(request.getScreeningId(), model, "入力に誤りがあります。");
        }
        try {
            var concessions = toConcessionOrders(request);
            var booking = bookingService.createBooking(authentication.getName(),
                    request.getScreeningId(),
                    request.getSeatIds(),
                    concessions);
            String qrImage = qrCodeService.generatePngBase64(booking.getQrCodeData());
            model.addAttribute("booking", booking);
            model.addAttribute("concessions", concessions);
            model.addAttribute("qrImage", qrImage);
            return "booking/confirmation";
        } catch (IllegalArgumentException | IllegalStateException ex) {
            return renderScreeningWithError(request.getScreeningId(), model, ex.getMessage());
        } catch (Exception ex) {
            return renderScreeningWithError(request.getScreeningId(), model, "予約処理に失敗しました。やり直してください。");
        }
    }

    private String renderScreeningWithError(Long screeningId, Model model, String error) {
        var screening = screeningRepository.findById(screeningId).orElseThrow();
        var seats = seatService.seatsForScreening(screeningId);
        Map<String, List<com.example.cinema.domain.Seat>> seatRows = new LinkedHashMap<>();
        seats.forEach(seat -> seatRows.computeIfAbsent(seat.getRowLabel(), k -> new ArrayList<>()).add(seat));
        model.addAttribute("screening", screening);
        model.addAttribute("seatRows", seatRows);
        model.addAttribute("reservedSeatIds", bookingSeatRepository.findReservedSeatIds(screeningId));
        model.addAttribute("bookingRequest", new BookingRequest());
        model.addAttribute("error", error);
        return "screening";
    }

    private List<ConcessionOrder> toConcessionOrders(BookingRequest request) {
        if (request.getConcessions() == null) return List.of();
        List<ConcessionOrder> list = new ArrayList<>();
        request.getConcessions().forEach(c -> {
            ConcessionOrder order = new ConcessionOrder();
            order.setItemName(c.getItemName());
            order.setQuantity(c.getQuantity());
            order.setUnitPrice(BigDecimal.valueOf(c.getUnitPrice()));
            list.add(order);
        });
        return list;
    }
}
