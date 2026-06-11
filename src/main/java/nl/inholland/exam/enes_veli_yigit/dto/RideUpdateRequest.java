package nl.inholland.exam.enes_veli_yigit.dto;

import lombok.Getter;
import lombok.Setter;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import java.time.LocalDateTime;

@Getter
@Setter
public class RideUpdateRequest {
    private String dropoffLocation;
    private LocalDateTime dropoffDateTime;
    private RideStatus status;
}