package nl.inholland.exam.enes_veli_yigit.service;

import lombok.RequiredArgsConstructor;
import nl.inholland.exam.enes_veli_yigit.dto.LoginRequest;
import nl.inholland.exam.enes_veli_yigit.dto.LoginResponse;
import nl.inholland.exam.enes_veli_yigit.model.Driver;
import nl.inholland.exam.enes_veli_yigit.repository.DriverRepository;
import nl.inholland.exam.enes_veli_yigit.security.JwtTokenProvider;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final DriverRepository driverRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final BCryptPasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest request) {
        Driver driver = driverRepository.findByName(request.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Driver not found"));

        if (!passwordEncoder.matches(request.getPassword(), driver.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password");
        }

        String token = jwtTokenProvider.createToken(driver.getName());
        return new LoginResponse(token);
    }
}