package nl.inholland.exam.enes_veli_yigit.repository;

import nl.inholland.exam.enes_veli_yigit.model.Ride;
import nl.inholland.exam.enes_veli_yigit.model.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByStatus(RideStatus status);
    List<Ride> findByTaxiId(Long taxiId);
    List<Ride> findByStatusAndTaxiId(RideStatus status, Long taxiId);
    boolean existsByTaxiIdAndStatus(Long taxiId, RideStatus status);
}