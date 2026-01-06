package com.example.cinema.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BookingRequest {
    @NotNull
    private Long screeningId;

    @NotEmpty
    private List<Long> seatIds;

    private List<ConcessionRequest> concessions;

    @Data
    public static class ConcessionRequest {
        @NotNull
        private String itemName;
        @NotNull
        @Min(1)
        @Max(20)
        private Integer quantity;
        @NotNull
        private Double unitPrice;
    }
}
