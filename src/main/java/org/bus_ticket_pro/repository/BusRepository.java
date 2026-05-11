package org.bus_ticket_pro.repository;

import org.bus_ticket_pro.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {
    boolean existsByPlateNumber(String plateNumber);
}