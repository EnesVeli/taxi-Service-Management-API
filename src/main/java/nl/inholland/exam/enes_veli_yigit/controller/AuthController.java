package nl.inholland.exam.enes_veli_yigit.controller;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.LoginRequest;
import nl.inholland.exam.enes_veli_yigit.dto.LoginResponse;
import nl.inholland.exam.enes_veli_yigit.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}