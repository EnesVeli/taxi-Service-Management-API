package nl.inholland.exam.enes_veli_yigit.dto;

import lombok.Getter;
import lombok.Setter;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import java.time.LocalDateTime;

@Getter
@Setter
public class RideRequest {
    private String pickupLocation;
    private String dropoffLocation;
    private Long taxiId;
    private LocalDateTime pickupDateTime;
    private RideStatus status;
}