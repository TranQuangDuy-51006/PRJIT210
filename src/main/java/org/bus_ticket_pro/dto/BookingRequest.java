package org.bus_ticket_pro.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter @Setter
public class BookingRequest {
    private Long tripId;
    private List<Long> seatIds;
    private String fullName;
    private String phone;
}