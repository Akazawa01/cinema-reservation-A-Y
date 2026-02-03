// package com.example.cinema.entity;

// import lombok.Getter;
// import lombok.Setter;

// @Getter
// @Setter
// public class Reservation {
//     private Long id;
//     private String date;
//     private String timeSlot;
//     private String menu;
// }

package com.example.cinema.entity;

import jakarta.persistence.*;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long staffId;
    private String date;
    private String timeSlot;
    private String menu;

    // ======= getter / setter =======
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStaffId() { return staffId; }
    public void setStaffId(Long staffId) { this.staffId = staffId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }

    public String getMenu() { return menu; }
    public void setMenu(String menu) { this.menu = menu; }
}
