package org.bus_ticket_pro.repository;

import org.bus_ticket_pro.dto.MonthlyRevenueDTO;
import org.bus_ticket_pro.dto.RevenueRouteDTO;
import org.bus_ticket_pro.dto.TopTripDTO;
import org.bus_ticket_pro.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StatisticsRepository extends JpaRepository<Ticket, Long> {

    // ================= REVENUE BY ROUTE =================

    @Query("""
        SELECT new org.bus_ticket_pro.dto.RevenueRouteDTO(
            r.id,
            lf.name,
            lt.name,
            SUM(t.totalAmount)
        )
        FROM Ticket t
        JOIN t.trip tr
        JOIN tr.route r
        JOIN r.fromLocation lf
        JOIN r.toLocation lt
        WHERE t.status = 'PAID'
        GROUP BY r.id, lf.name, lt.name
        ORDER BY SUM(t.totalAmount) DESC
    """)
    List<RevenueRouteDTO> getRevenueByRoute();

    // ================= MONTHLY REVENUE =================

    @Query(value = """
        SELECT
            MONTH(booking_time) AS month,
            YEAR(booking_time) AS year,
            SUM(total_amount) AS revenue
        FROM tickets
        WHERE status = 'PAID'
        GROUP BY YEAR(booking_time), MONTH(booking_time)
        ORDER BY year DESC, month DESC
    """, nativeQuery = true)
    List<Object[]> getMonthlyRevenueRaw();

    // ================= TOP 5 TRIPS =================

    @Query("""
        SELECT new org.bus_ticket_pro.dto.TopTripDTO(
            tr.id,
            lf.name,
            lt.name,
            tr.departureDate,
            tr.departureTime,
            COUNT(t.id)
        )
        FROM Ticket t
        JOIN t.trip tr
        JOIN tr.route r
        JOIN r.fromLocation lf
        JOIN r.toLocation lt
        GROUP BY
            tr.id,
            lf.name,
            lt.name,
            tr.departureDate,
            tr.departureTime
        ORDER BY COUNT(t.id) DESC
    """)
    List<TopTripDTO> getTopTrips();

}