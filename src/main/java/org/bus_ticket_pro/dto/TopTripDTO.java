package org.bus_ticket_pro.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class TopTripDTO {

    private Long tripId;

    private String fromLocation;

    private String toLocation;

    private LocalDate departureDate;

    private LocalTime departureTime;

    private Long totalBookings;

    public TopTripDTO(Long tripId,
                      String fromLocation,
                      String toLocation,
                      LocalDate departureDate,
                      LocalTime departureTime,
                      Long totalBookings) {

        this.tripId = tripId;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.totalBookings = totalBookings;
    }

    public Long getTripId() {
        return tripId;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public Long getTotalBookings() {
        return totalBookings;
    }

}