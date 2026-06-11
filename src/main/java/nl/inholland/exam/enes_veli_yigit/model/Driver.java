package nl.inholland.exam.enes_veli_yigit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String licenseNumber;
    private String passwordHash;

    @OneToOne
    @JoinColumn(name = "taxi_id")
    private Taxi taxi;
}