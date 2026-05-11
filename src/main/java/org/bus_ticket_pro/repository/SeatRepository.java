package org.bus_ticket_pro.repository;

import jakarta.persistence.LockModeType;
import org.bus_ticket_pro.entity.Seat;
import org.bus_ticket_pro.entity.SeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByTripId(Long tripId);

    // Thêm hàm này để khóa các ghế đang xử lý, tránh race condition
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Seat s WHERE s.id IN :ids")
    List<Seat> findAllByIdWithLock(List<Long> ids);

    List<Seat> findByTripIdAndStatus(Long tripId, SeatStatus status);
}