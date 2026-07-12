package com.example.carrental.service;

import com.example.carrental.model.Rental;
import com.example.carrental.model.repository.RentalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith({MockitoExtension.class})
public class RentalServiceTest {

    @Mock
    private RentalRepository rentalRepository;

    private RentalService rentalService;

    @BeforeEach
    void setUp() {
        rentalService = new RentalService(rentalRepository);
    }

    @Test
    void shouldReturnListOfRentals() throws SQLException {
        Rental rental1 = new Rental();
        Rental rental2 = new Rental();
        List<Rental> expectedRentals = Arrays.asList(rental1, rental2);
        when(rentalRepository.loadAllRentals()).thenReturn(expectedRentals);
        List<Rental> actualRentals = rentalService.loadAllRentals();
        assertEquals(expectedRentals, actualRentals, "The list of rentals must be returned correctly by the repository");
        verify(rentalRepository, times(1)).loadAllRentals();
    }

    @Test
    void shouldCallRepositoryCreate() throws SQLException {
        Rental newRental = new Rental();
        rentalService.create(newRental);
        verify(rentalRepository, times(1)).create(newRental);
    }

    @Test
    void shouldCallRepositoryModify() throws SQLException {
        Rental rentalToModify = new Rental();
        rentalService.modify(rentalToModify);
        verify(rentalRepository, times(1)).modify(rentalToModify);
    }

    @Test
    void shouldCallRepositoryDeleteById() throws SQLException {
        String rentalId = "test-rental-uuid";
        rentalService.deleteById(rentalId);
        verify(rentalRepository, times(1)).deleteById(rentalId);
    }
}
