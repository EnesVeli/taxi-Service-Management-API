package nl.inholland.exam.enes_veli_yigit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Taxi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String licensePlate;
    private String model;
    private int passengerCapacity;

    @OneToOne(mappedBy = "taxi")
    private Driver driver;

    @OneToMany(mappedBy = "taxi")
    private List<Ride> rides = new ArrayList<>();
}
