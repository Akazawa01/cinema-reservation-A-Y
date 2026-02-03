package com.example.cinema.controller;

import com.example.cinema.entity.Reservation;
import com.example.cinema.repository.ReservationRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationRepository reservationRepository;

    public ReservationController(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    // =========================
    // 予約画面（GET）
    // =========================
    @GetMapping("/new")
    public String newReservation(Model model) {

        model.addAttribute("reservation", new Reservation());

        List<Map<String, Object>> staffs = List.of(
                Map.of("id", 1L, "name", "スタッフA"),
                Map.of("id", 2L, "name", "スタッフB")
        );

        model.addAttribute("staffs", staffs);

        return "reservation_form";
    }

    // =========================
    // 予約登録（POST）
    // =========================
    @PostMapping("/new")
    public String createReservation(
            @RequestParam Long staffId,
            @RequestParam String date,
            @RequestParam String timeSlot,
            @RequestParam String menu
    ) {
        Reservation reservation = new Reservation();
        reservation.setStaffId(staffId);
        reservation.setDate(date);
        reservation.setTimeSlot(timeSlot);
        reservation.setMenu(menu);

        // DB に保存
        reservationRepository.save(reservation);

        return "redirect:/reservation/history";
    }

    // =========================
    // 予約履歴画面（GET）
    // =========================
    @GetMapping("/history")
    public String reservationHistory(Model model) {

        // DB から全予約を取得
        List<Reservation> reservations = reservationRepository.findAll();

        model.addAttribute("reservations", reservations);

        return "reservation_history";
    }

    // =========================
    // 空き時間枠取得（Ajax用）
    // =========================
    @GetMapping("/available-slots")
    @ResponseBody
    public List<String> getAvailableSlots(
            @RequestParam Long staffId,
            @RequestParam String date) {

        // ここで本当は DB と照合して既存予約と被らない時間を返す
        // まずはテスト用に固定の時間リストを返す
        return List.of("10:00", "11:00", "14:00", "15:00");
    }

}
