package nl.inholland.exam.enes_veli_yigit.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DriverResponse {
    private long id;
    private String name;
    private String licenseNumber;
}