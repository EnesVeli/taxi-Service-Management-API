package nl.inholland.exam.enes_veli_yigit.service;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.RideRequest;
import nl.inholland.exam.enes_veli_yigit.dto.RideResponse;
import nl.inholland.exam.enes_veli_yigit.dto.RideUpdateRequest;
import nl.inholland.exam.enes_veli_yigit.exception.RideValidationException;
import nl.inholland.exam.enes_veli_yigit.model.Ride;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import nl.inholland.exam.enes_veli_yigit.model.Taxi;
import nl.inholland.exam.enes_veli_yigit.repository.RideRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final TaxiService taxiService;

    public RideResponse createRide(RideRequest request) {
        Taxi taxi = taxiService.getTaxiById(request.getTaxiId());

        if (taxi.getDriver() == null) {
            throw new RideValidationException("Taxi has no driver assigned");
        }

        if (request.getStatus() != RideStatus.REQUESTED) {
            throw new RideValidationException("Ride status must be REQUESTED on creation");
        }

        if (request.getPickupDateTime().isBefore(LocalDateTime.now())) {
            throw new RideValidationException("Pickup time must not be in the past");
        }

        if (rideRepository.existsByTaxiIdAndStatus(request.getTaxiId(), RideStatus.REQUESTED)) {
            throw new RideValidationException("Taxi already has a ride with status REQUESTED");
        }

        Ride ride = new Ride();
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropoffLocation(request.getDropoffLocation());
        ride.setPickupDateTime(request.getPickupDateTime());
        ride.setTaxi(taxi);
        ride.setStatus(request.getStatus());

        return toResponse(rideRepository.save(ride));
    }

    public List<RideResponse> getAllRides(RideStatus status, Long taxiId) {
        List<Ride> rides;

        if (status != null && taxiId != null) {
            rides = rideRepository.findByStatusAndTaxiId(status, taxiId);
        } else if (status != null) {
            rides = rideRepository.findByStatus(status);
        } else if (taxiId != null) {
            rides = rideRepository.findByTaxiId(taxiId);
        } else {
            rides = rideRepository.findAll();
        }

        return rides.stream().map(this::toResponse).toList();
    }

    public RideResponse updateRide(Long id, RideUpdateRequest request) {
        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ride not found"));

        if (request.getDropoffLocation() != null) {
            ride.setDropoffLocation(request.getDropoffLocation());
        }
        if (request.getDropoffDateTime() != null) {
            ride.setDropoffDateTime(request.getDropoffDateTime());
        }
        if (request.getStatus() != null) {
            ride.setStatus(request.getStatus());
        }

        return toResponse(rideRepository.save(ride));
    }

    private RideResponse toResponse(Ride ride) {
        return new RideResponse(
                ride.getId(),
                ride.getPickupLocation(),
                ride.getDropoffLocation(),
                ride.getPickupDateTime(),
                ride.getDropoffDateTime(),
                ride.getStatus()
        );
    }
}