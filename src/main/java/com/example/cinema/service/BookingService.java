package com.example.cinema.service;

import com.example.cinema.domain.*;
import com.example.cinema.repository.AppUserRepository;
import com.example.cinema.repository.BookingRepository;
import com.example.cinema.repository.BookingSeatRepository;
import com.example.cinema.repository.NotificationLogRepository;
import com.example.cinema.repository.ScreeningRepository;
import com.example.cinema.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final ScreeningRepository screeningRepository;
    private final SeatRepository seatRepository;
    private final AppUserRepository appUserRepository;
    private final NotificationLogRepository notificationLogRepository;

    @Transactional
    public Booking createBooking(String userEmail, Long screeningId, List<Long> seatIds, List<ConcessionOrder> concessions) {
        if (seatIds.size() == 0 || seatIds.size() > 10) {
            throw new IllegalArgumentException("座席は1〜10席で選択してください。");
        }
        AppUser user = appUserRepository.findByEmail(userEmail)
                .orElseThrow(() -> new org.springframework.security.core.userdetails.UsernameNotFoundException("user not found: " + userEmail));
        Screening screening = screeningRepository.findById(screeningId).orElseThrow();

        var conflicts = bookingSeatRepository.findConflicts(screeningId, seatIds);
        if (!conflicts.isEmpty()) {
            throw new IllegalStateException("選択した座席の一部が既に予約されています。");
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setScreening(screening);
        booking.setStatus(BookingStatus.PENDING_PAYMENT);
        booking.setTotalPrice(screening.getBasePrice().multiply(BigDecimal.valueOf(seatIds.size())));
        booking.setQrCodeData(generateQrToken());

        List<Seat> seats = seatRepository.findAllById(seatIds);
        seats.forEach(seat -> {
            BookingSeat bs = new BookingSeat();
            bs.setBooking(booking);
            bs.setSeat(seat);
            bs.setPrice(screening.getBasePrice());
            booking.getSeats().add(bs);
        });

        if (concessions != null) {
            concessions.forEach(c -> {
                c.setBooking(booking);
                booking.getConcessionOrders().add(c);
                booking.setTotalPrice(booking.getTotalPrice()
                        .add(c.getUnitPrice().multiply(BigDecimal.valueOf(c.getQuantity()))));
            });
        }

        Booking saved = bookingRepository.save(booking);
        notificationLogRepository.save(buildNotification(saved, "WEBHOOK", "SENT"));
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Booking> bookingsForUser(Long userId) {
        return bookingRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    private NotificationLog buildNotification(Booking booking, String channel, String status) {
        NotificationLog log = new NotificationLog();
        log.setBooking(booking);
        log.setChannel(channel);
        log.setStatus(status);
        log.setPayload("決済完了と同時に店舗へ通知済み");
        return log;
    }

    private String generateQrToken() {
        byte[] bytes = new byte[12];
        new SecureRandom().nextBytes(bytes);
        StringBuilder sb = new StringBuilder("QR-");
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}
