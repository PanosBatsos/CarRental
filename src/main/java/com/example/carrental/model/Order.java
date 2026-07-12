package com.example.carrental.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private String id;
    private String customerId;
    private String requestedCategory;
    private String carId;
    private LocalDate startDate;
    private LocalDate endDate;
    private OrderStatus status;
}
