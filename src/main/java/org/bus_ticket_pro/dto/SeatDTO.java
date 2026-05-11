package org.bus_ticket_pro.dto;

import lombok.*;

@Getter @Setter
public class SeatDTO {
    private Long id;
    private String seatNumber;
    private String status;
    private boolean available;
}