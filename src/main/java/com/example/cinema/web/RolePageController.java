package com.example.cinema.web;

import com.example.cinema.service.ShiftService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalTime;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Controller
@RequiredArgsConstructor
public class RolePageController {
    private final ShiftService shiftService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());
        if (roles.contains("ROLE_ADMIN")) {
            return "redirect:/admin/dashboard";
        }
        if (roles.contains("ROLE_STAFF")) {
            return "redirect:/staff/dashboard";
        }
        if (roles.contains("ROLE_CUSTOMER")) {
            return "redirect:/customer/dashboard";
        }
        return "redirect:/";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("recentReservations", List.of());
        return "admin_dashboard";
    }

    @GetMapping("/staff/dashboard")
    public String staffDashboard(Model model) {
        model.addAttribute("todayReservations", List.of());
        return "staff_dashboard";
    }

    @GetMapping("/customer/dashboard")
    public String customerDashboard(Model model) {
        model.addAttribute("userReservations", List.of());
        return "customer_dashboard";
    }

    @GetMapping("/admin/reservations")
    public String adminReservations(Model model) {
        model.addAttribute("allReservations", List.of());
        return "admin_reservations";
    }

    @GetMapping("/admin/shifts")
    public String adminShifts(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                              @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                              Model model) {
        model.addAttribute("staffs", shiftService.staffUsers());
        model.addAttribute("allShifts", shiftService.allShifts(startDate, endDate));
        return "admin_shifts";
    }

    @PostMapping("/admin/shifts/create-update")
    public String adminShiftCreateUpdate(@RequestParam Long staffId,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime endTime) {
        if (!endTime.isAfter(startTime)) {
            return "redirect:/admin/shifts?error=invalidTime";
        }
        shiftService.createOrUpdateForAdmin(staffId, date, startTime, endTime);
        return "redirect:/admin/shifts?success=shiftUpdated";
    }

    @PostMapping("/admin/shifts/{id}/delete")
    public String adminShiftDelete(@PathVariable Long id) {
        shiftService.deleteShift(id);
        return "redirect:/admin/shifts?success=shiftDeleted";
    }

    @GetMapping("/admin/statistics")
    public String adminStatistics(Model model) {
        LocalDate today = LocalDate.now();
        model.addAttribute("startDate", today);
        model.addAttribute("endDate", today);
        model.addAttribute("reservationCountByMenu", Map.of());
        model.addAttribute("reservationCountByStaff", Map.of());
        return "admin_statistics";
    }

    @GetMapping("/staff/reservations")
    public String staffReservations(Model model) {
        model.addAttribute("staffReservations", List.of());
        return "staff_reservations";
    }

    @GetMapping("/staff/shifts")
    public String staffShifts(Authentication authentication, Model model) {
        if (authentication == null) {
            return "redirect:/login";
        }
        model.addAttribute("staffShifts", shiftService.staffShifts(authentication.getName()));
        return "staff_shift_management";
    }

    @PostMapping("/staff/shifts")
    public String staffShiftCreateUpdate(Authentication authentication,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime,
                                         @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime endTime) {
        if (authentication == null) {
            return "redirect:/login";
        }
        if (!endTime.isAfter(startTime)) {
            return "redirect:/staff/shifts?error=invalidTime";
        }
        shiftService.createOrUpdateForStaff(authentication.getName(), date, startTime, endTime);
        return "redirect:/staff/shifts?success=shiftUpdated";
    }

    @PostMapping("/staff/shifts/{id}/delete")
    public String staffShiftDelete(Authentication authentication, @PathVariable Long id) {
        if (authentication == null) {
            return "redirect:/login";
        }
        shiftService.deleteStaffShift(authentication.getName(), id);
        return "redirect:/staff/shifts?success=shiftDeleted";
    }

    // @GetMapping("/reservation/new")
    // public String reservationForm(Model model) {
    //     Map<String, Object> reservation = new HashMap<>();
    //     reservation.put("id", null);
    //     reservation.put("staff", null);
    //     reservation.put("date", null);
    //     reservation.put("timeSlot", null);
    //     reservation.put("menu", null);
    //     model.addAttribute("reservation", reservation);
    //     model.addAttribute("staffs", List.of());
    //     return "reservation_form";
    // }

    // @GetMapping("/reservation/history")
    // public String reservationHistory(Model model) {
    //     model.addAttribute("userReservations", List.of());
    //     return "reservation_history";
    // }
}
