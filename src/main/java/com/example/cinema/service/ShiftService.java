package com.example.cinema.service;

import com.example.cinema.domain.AppUser;
import com.example.cinema.domain.Role;
import com.example.cinema.domain.Shift;
import com.example.cinema.repository.AppUserRepository;
import com.example.cinema.repository.ShiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShiftService {
    private final ShiftRepository shiftRepository;
    private final AppUserRepository appUserRepository;

    @Transactional(readOnly = true)
    public List<AppUser> staffUsers() {
        return appUserRepository.findByRole(Role.STAFF);
    }

    @Transactional(readOnly = true)
    public List<Shift> allShifts(LocalDate startDate, LocalDate endDate) {
        if (startDate != null && endDate != null) {
            return shiftRepository.findByDateBetweenOrderByDateAscStartTimeAsc(startDate, endDate);
        }
        if (startDate != null) {
            return shiftRepository.findByDateGreaterThanEqualOrderByDateAscStartTimeAsc(startDate);
        }
        if (endDate != null) {
            return shiftRepository.findByDateLessThanEqualOrderByDateAscStartTimeAsc(endDate);
        }
        return shiftRepository.findAllByOrderByDateAscStartTimeAsc();
    }

    @Transactional(readOnly = true)
    public List<Shift> staffShifts(String staffEmail) {
        AppUser staff = staffByEmail(staffEmail);
        return shiftRepository.findByStaffIdOrderByDateAscStartTimeAsc(staff.getId());
    }

    @Transactional
    public Shift createOrUpdateForAdmin(Long staffId, LocalDate date, LocalTime startTime, LocalTime endTime) {
        AppUser staff = appUserRepository.findById(staffId)
                .orElseThrow(() -> new UsernameNotFoundException("staff not found"));
        if (staff.getRole() != Role.STAFF) {
            throw new IllegalArgumentException("staff role required");
        }
        return upsertShift(staff, date, startTime, endTime);
    }

    @Transactional
    public Shift createOrUpdateForStaff(String staffEmail, LocalDate date, LocalTime startTime, LocalTime endTime) {
        AppUser staff = staffByEmail(staffEmail);
        return upsertShift(staff, date, startTime, endTime);
    }

    @Transactional
    public void deleteShift(Long shiftId) {
        shiftRepository.deleteById(shiftId);
    }

    @Transactional
    public void deleteStaffShift(String staffEmail, Long shiftId) {
        AppUser staff = staffByEmail(staffEmail);
        Shift shift = shiftRepository.findById(shiftId)
                .orElseThrow(() -> new IllegalArgumentException("shift not found"));
        if (!shift.getStaff().getId().equals(staff.getId())) {
            throw new IllegalArgumentException("forbidden");
        }
        shiftRepository.delete(shift);
    }

    private Shift upsertShift(AppUser staff, LocalDate date, LocalTime startTime, LocalTime endTime) {
        return shiftRepository.findByStaffIdAndDateAndStartTime(staff.getId(), date, startTime)
                .map(existing -> {
                    existing.setEndTime(endTime);
                    return shiftRepository.save(existing);
                })
                .orElseGet(() -> {
                    Shift shift = new Shift();
                    shift.setStaff(staff);
                    shift.setDate(date);
                    shift.setStartTime(startTime);
                    shift.setEndTime(endTime);
                    return shiftRepository.save(shift);
                });
    }

    private AppUser staffByEmail(String email) {
        AppUser staff = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
        if (staff.getRole() != Role.STAFF) {
            throw new IllegalArgumentException("staff role required");
        }
        return staff;
    }
}
