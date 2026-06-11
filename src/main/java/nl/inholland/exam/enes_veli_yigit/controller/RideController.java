package nl.inholland.exam.enes_veli_yigit.controller;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.RideRequest;
import nl.inholland.exam.enes_veli_yigit.dto.RideResponse;
import nl.inholland.exam.enes_veli_yigit.dto.RideUpdateRequest;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import nl.inholland.exam.enes_veli_yigit.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping
    public ResponseEntity<RideResponse> createRide(@RequestBody RideRequest request) {
        return ResponseEntity.status(201).body(rideService.createRide(request));
    }

    @GetMapping
    public ResponseEntity<List<RideResponse>> getAllRides(
            @RequestParam(required = false) RideStatus status,
            @RequestParam(required = false) Long taxiId) {
        return ResponseEntity.ok(rideService.getAllRides(status, taxiId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<RideResponse> updateRide(
            @PathVariable Long id,
            @RequestBody RideUpdateRequest request) {
        return ResponseEntity.ok(rideService.updateRide(id, request));
    }
}