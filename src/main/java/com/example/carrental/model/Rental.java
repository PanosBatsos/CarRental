package com.example.carrental.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rental {
    private String id;
    private String customerId;
    private String carId;
    private String orderId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;
}
