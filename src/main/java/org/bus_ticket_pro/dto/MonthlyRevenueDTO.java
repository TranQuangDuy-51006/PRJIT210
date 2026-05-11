package org.bus_ticket_pro.dto;

public class MonthlyRevenueDTO {

    private Integer month;

    private Integer year;

    private Double revenue;

    public MonthlyRevenueDTO(Integer month,
                             Integer year,
                             Double revenue) {

        this.month = month;
        this.year = year;
        this.revenue = revenue;
    }

    public Integer getMonth() {
        return month;
    }

    public Integer getYear() {
        return year;
    }

    public Double getRevenue() {
        return revenue;
    }

}