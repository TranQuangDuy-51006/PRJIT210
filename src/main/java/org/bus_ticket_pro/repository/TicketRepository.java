package org.bus_ticket_pro.repository;

import org.bus_ticket_pro.entity.Ticket;
import org.bus_ticket_pro.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByTicketCode(String ticketCode);

    List<Ticket> findByUserId(Long userId);

    // Tìm vé theo mã vé + số điện thoại (dùng cho CORE-07)
    @Query("SELECT t FROM Ticket t WHERE t.ticketCode = :ticketCode AND t.phone = :phone")
    Optional<Ticket> findByTicketCodeAndPhone(String ticketCode, String phone);

    List<Ticket> findByStatus(TicketStatus status);
}