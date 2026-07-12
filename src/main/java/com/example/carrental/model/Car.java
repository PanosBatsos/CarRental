package com.example.carrental.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
@Data
public class Car {
    private String id;
    private String licencePlate;
    private String brand;
    private String model;
    private String category;
    private CarStatus status;



}
