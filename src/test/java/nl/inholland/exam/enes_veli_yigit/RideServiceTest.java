package nl.inholland.exam.enes_veli_yigit;

import nl.inholland.exam.enes_veli_yigit.dto.RideRequest;
import nl.inholland.exam.enes_veli_yigit.exception.RideValidationException;
import nl.inholland.exam.enes_veli_yigit.model.Driver;
import nl.inholland.exam.enes_veli_yigit.model.Ride;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import nl.inholland.exam.enes_veli_yigit.model.Taxi;
import nl.inholland.exam.enes_veli_yigit.repository.RideRepository;
import nl.inholland.exam.enes_veli_yigit.service.RideService;
import nl.inholland.exam.enes_veli_yigit.service.TaxiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RideServiceTest {

    @Mock
    private RideRepository rideRepository;

    @Mock
    private TaxiService taxiService;

    @InjectMocks
    private RideService rideService;

    private Taxi taxiWithDriver;
    private Taxi taxiWithoutDriver;
    private RideRequest validRequest;

    @BeforeEach
    void setUp() {
        Driver driver = new Driver();
        driver.setName("John Driver");

        taxiWithDriver = new Taxi();
        taxiWithDriver.setId(1L);
        taxiWithDriver.setDriver(driver);

        taxiWithoutDriver = new Taxi();
        taxiWithoutDriver.setId(2L);
        taxiWithoutDriver.setDriver(null);

        validRequest = new RideRequest();
        validRequest.setPickupLocation("Amsterdam");
        validRequest.setDropoffLocation("Utrecht");
        validRequest.setTaxiId(1L);
        validRequest.setPickupDateTime(LocalDateTime.now().plusDays(1));
        validRequest.setStatus(RideStatus.REQUESTED);
    }

    // --- Unit Tests for Rules ---

    @Test
    void createRide_whenValid_shouldReturnRideResponse() {
        // Arrange
        when(taxiService.getTaxiById(1L)).thenReturn(taxiWithDriver);
        when(rideRepository.existsByTaxiIdAndStatus(1L, RideStatus.REQUESTED)).thenReturn(false);
        Ride savedRide = new Ride();
        savedRide.setId(1L);
        savedRide.setPickupLocation("Amsterdam");
        savedRide.setDropoffLocation("Utrecht");
        savedRide.setPickupDateTime(validRequest.getPickupDateTime());
        savedRide.setStatus(RideStatus.REQUESTED);
        when(rideRepository.save(any(Ride.class))).thenReturn(savedRide);

        // Act
        var result = rideService.createRide(validRequest);

        // Assert
        assertNotNull(result);
        assertEquals("Amsterdam", result.getPickupLocation());
        assertEquals(RideStatus.REQUESTED, result.getStatus());
        verify(rideRepository).save(any(Ride.class));
    }

    @Test
    void createRide_whenTaxiHasNoDriver_shouldThrowRideValidationException() {
        // Arrange
        validRequest.setTaxiId(2L);
        when(taxiService.getTaxiById(2L)).thenReturn(taxiWithoutDriver);

        // Act & Assert
        assertThrows(RideValidationException.class, () -> rideService.createRide(validRequest));
        verify(rideRepository, never()).save(any(Ride.class));
    }

    @Test
    void createRide_whenStatusIsNotRequested_shouldThrowRideValidationException() {
        // Arrange
        when(taxiService.getTaxiById(1L)).thenReturn(taxiWithDriver);
        validRequest.setStatus(RideStatus.IN_PROGRESS);

        // Act & Assert
        assertThrows(RideValidationException.class, () -> rideService.createRide(validRequest));
        verify(rideRepository, never()).save(any(Ride.class));
    }

    @Test
    void createRide_whenPickupDateIsInPast_shouldThrowRideValidationException() {
        // Arrange
        when(taxiService.getTaxiById(1L)).thenReturn(taxiWithDriver);
        validRequest.setPickupDateTime(LocalDateTime.now().minusDays(1));

        // Act & Assert
        assertThrows(RideValidationException.class, () -> rideService.createRide(validRequest));
        verify(rideRepository, never()).save(any(Ride.class));
    }

    @Test
    void createRide_whenTaxiAlreadyHasRequestedRide_shouldThrowRideValidationException() {
        // Arrange
        when(taxiService.getTaxiById(1L)).thenReturn(taxiWithDriver);
        when(rideRepository.existsByTaxiIdAndStatus(1L, RideStatus.REQUESTED)).thenReturn(true);

        // Act & Assert
        assertThrows(RideValidationException.class, () -> rideService.createRide(validRequest));
        verify(rideRepository, never()).save(any(Ride.class));
    }
}