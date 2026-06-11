package nl.inholland.exam.enes_veli_yigit.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DriverRequest {
    private String name;
    private String licenseNumber;
    private String password;
    private Long taxiId;
}