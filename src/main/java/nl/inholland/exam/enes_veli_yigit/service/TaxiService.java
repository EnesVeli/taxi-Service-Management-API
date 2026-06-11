package nl.inholland.exam.enes_veli_yigit.service;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.DriverResponse;
import nl.inholland.exam.enes_veli_yigit.dto.RideResponse;
import nl.inholland.exam.enes_veli_yigit.dto.TaxiRequest;
import nl.inholland.exam.enes_veli_yigit.dto.TaxiResponse;
import nl.inholland.exam.enes_veli_yigit.model.Taxi;
import nl.inholland.exam.enes_veli_yigit.repository.TaxiRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaxiService {

    private final TaxiRepository taxiRepository;

    public List<TaxiResponse> getAllTaxis() {
        return taxiRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public TaxiResponse createTaxi(TaxiRequest request) {
        Taxi taxi = new Taxi();
        taxi.setLicensePlate(request.getLicensePlate());
        taxi.setModel(request.getModel());
        taxi.setPassengerCapacity(request.getPassengerCapacity());
        return toResponse(taxiRepository.save(taxi));
    }

    public Taxi getTaxiById(Long id) {
        return taxiRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Taxi not found"));
    }

    private TaxiResponse toResponse(Taxi taxi) {
        DriverResponse driverResponse = null;
        if (taxi.getDriver() != null) {
            driverResponse = new DriverResponse(
                    taxi.getDriver().getId(),
                    taxi.getDriver().getName(),
                    taxi.getDriver().getLicenseNumber()
            );
        }

        List<RideResponse> rideResponses = taxi.getRides().stream()
                .map(ride -> new RideResponse(
                        ride.getId(),
                        ride.getPickupLocation(),
                        ride.getDropoffLocation(),
                        ride.getPickupDateTime(),
                        ride.getDropoffDateTime(),
                        ride.getStatus()
                ))
                .toList();

        return new TaxiResponse(
                taxi.getId(),
                taxi.getLicensePlate(),
                taxi.getModel(),
                taxi.getPassengerCapacity(),
                driverResponse,
                rideResponses
        );
    }
}