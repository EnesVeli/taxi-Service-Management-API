package nl.inholland.exam.enes_veli_yigit.service;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.DriverRequest;
import nl.inholland.exam.enes_veli_yigit.dto.DriverResponse;
import nl.inholland.exam.enes_veli_yigit.model.Driver;
import nl.inholland.exam.enes_veli_yigit.model.Taxi;
import nl.inholland.exam.enes_veli_yigit.repository.DriverRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;
    private final TaxiService taxiService;
    private final BCryptPasswordEncoder passwordEncoder;

    public DriverResponse createDriver(DriverRequest request) {
        Taxi taxi = taxiService.getTaxiById(request.getTaxiId());

        Driver driver = new Driver();
        driver.setName(request.getName());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        driver.setTaxi(taxi);

        Driver saved = driverRepository.save(driver);
        return new DriverResponse(saved.getId(), saved.getName(), saved.getLicenseNumber());
    }

    public Driver getDriverByName(String name) {
        return driverRepository.findByName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Driver not found"));
    }
}