package org.bus_ticket_pro.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Khai báo Enum ngay trong file này để đảm bảo
 * trình biên dịch luôn tìm thấy symbol BusStatus.
 */
enum BusStatus {
    ACTIVE,
    MAINTENANCE
}

@Entity
@Table(name = "buses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plate_number", unique = true, nullable = false, length = 20)
    private String plateNumber;

    @Column(name = "bus_type", nullable = false, length = 100)
    private String busType;

    @Column(name = "total_seats", nullable = false)
    private Integer totalSeats;

    @Column(name = "driver_name", length = 100)
    private String driverName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BusStatus status = BusStatus.ACTIVE;
}