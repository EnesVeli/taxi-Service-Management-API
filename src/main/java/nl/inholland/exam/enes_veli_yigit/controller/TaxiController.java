package nl.inholland.exam.enes_veli_yigit.controller;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.TaxiRequest;
import nl.inholland.exam.enes_veli_yigit.dto.TaxiResponse;
import nl.inholland.exam.enes_veli_yigit.service.TaxiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/taxis")
@RequiredArgsConstructor
public class TaxiController {

    private final TaxiService taxiService;

    @GetMapping
    public ResponseEntity<List<TaxiResponse>> getAllTaxis() {
        return ResponseEntity.ok(taxiService.getAllTaxis());
    }

    @PostMapping
    public ResponseEntity<TaxiResponse> createTaxi(@RequestBody TaxiRequest request) {
        return ResponseEntity.status(201).body(taxiService.createTaxi(request));
    }
}