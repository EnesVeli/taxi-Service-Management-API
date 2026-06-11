package nl.inholland.exam.enes_veli_yigit.repository;

import nl.inholland.exam.enes_veli_yigit.model.Taxi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaxiRepository extends JpaRepository<Taxi, Long> {
}
