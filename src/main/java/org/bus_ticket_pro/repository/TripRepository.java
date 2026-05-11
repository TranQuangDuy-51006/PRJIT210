package org.bus_ticket_pro.repository;

import org.bus_ticket_pro.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    @Query("SELECT t FROM Trip t WHERE t.route.fromLocation.id = :fromId " +
            "AND t.route.toLocation.id = :toId AND t.departureDate = :date " +
            "AND t.status = 'ACTIVE'")
    List<Trip> searchTrips(Integer fromId, Integer toId, LocalDate date);
}