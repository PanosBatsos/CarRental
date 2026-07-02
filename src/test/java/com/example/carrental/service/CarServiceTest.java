package com.example.carrental.service;

import com.example.carrental.model.Car;

import com.example.carrental.model.repository.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;;

@ExtendWith(MockitoExtension.class)
public class CarServiceTest {
    @Mock
    private CarRepository carRepository;


    private CarService carService;

    @BeforeEach
    void setUp() {
        this.carService = new CarService(carRepository);
    }


    @Test
    void shouldReturnListOfCars() throws SQLException {

        Car car1 = new Car();
        Car car2 = new Car();
        List<Car> expectedCars = Arrays.asList(car1, car2);


        when(carRepository.loadAllCars()).thenReturn(expectedCars);


        List<Car> actualCars = carService.loadAllCars();
        assertEquals(expectedCars, actualCars, "List of actual cars must be the same with the list from repository");


        verify(carRepository, times(1)).loadAllCars();
    }

    @Test
    void shouldCallRepositoryCreate() throws SQLException {
        Car carToCreate = new Car();

        carService.create(carToCreate);
        verify(carRepository, times(1)).create(carToCreate);
    }

    @Test
    void shouldCallRepositoryModify() throws SQLException {
        Car carToModify = new Car();
        String oldLicencePlate = "ABC-1234";
        carService.modify(carToModify, oldLicencePlate);
        verify(carRepository, times(1)).modify(carToModify, oldLicencePlate);
    }

    @Test
    void shouldCallRepositoryDeleteById() throws SQLException {
        String carId = "my-uuid-123";
        carService.deleteById(carId);
        verify(carRepository, times(1)).deleteById(carId);
    }
}

