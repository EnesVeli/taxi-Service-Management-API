package nl.inholland.exam.enes_veli_yigit.controller;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.DriverRequest;
import nl.inholland.exam.enes_veli_yigit.dto.DriverResponse;
import nl.inholland.exam.enes_veli_yigit.service.DriverService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @PostMapping
    public ResponseEntity<DriverResponse> createDriver(@RequestBody DriverRequest request) {
        return ResponseEntity.status(201).body(driverService.createDriver(request));
    }
}