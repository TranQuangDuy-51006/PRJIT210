package org.bus_ticket_pro.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter @Setter
public class TripSearchRequest {
    private Integer fromLocationId;
    private Integer toLocationId;
    private LocalDate departureDate;
}