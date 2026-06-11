package nl.inholland.exam.enes_veli_yigit.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class RideResponse {
    private long id;
    private String pickupLocation;
    private String dropoffLocation;
    private LocalDateTime pickupDateTime;
    private LocalDateTime dropoffDateTime;
    private RideStatus status;
}