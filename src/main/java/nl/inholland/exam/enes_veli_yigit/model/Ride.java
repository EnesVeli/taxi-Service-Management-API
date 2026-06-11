package nl.inholland.exam.enes_veli_yigit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String pickupLocation;
    private String dropoffLocation;
    private LocalDateTime pickupDateTime;
    private LocalDateTime dropoffDateTime;

    @ManyToOne
    @JoinColumn(name = "taxi_id")
    private Taxi taxi;

    @Enumerated(EnumType.STRING)
    private RideStatus status;
}