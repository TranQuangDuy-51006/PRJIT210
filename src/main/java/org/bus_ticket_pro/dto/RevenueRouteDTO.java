package org.bus_ticket_pro.dto;

public class RevenueRouteDTO {

    private Long routeId;

    private String fromLocation;

    private String toLocation;

    private Double totalRevenue;

    public RevenueRouteDTO(Long routeId,
                           String fromLocation,
                           String toLocation,
                           Double totalRevenue) {

        this.routeId = routeId;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.totalRevenue = totalRevenue;
    }

    public Long getRouteId() {
        return routeId;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

}