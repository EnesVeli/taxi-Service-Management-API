package nl.inholland.exam.enes_veli_yigit.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaxiRequest {
    private String licensePlate;
    private String model;
    private int passengerCapacity;
}