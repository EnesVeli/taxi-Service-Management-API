package nl.inholland.exam.enes_veli_yigit.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class TaxiResponse {
    private long id;
    private String licensePlate;
    private String model;
    private int passengerCapacity;
    private DriverResponse driver;
    private List<RideResponse> rides;
}