package org.bus_ticket_pro.service;

import org.bus_ticket_pro.dto.MonthlyRevenueDTO;
import org.bus_ticket_pro.dto.RevenueRouteDTO;
import org.bus_ticket_pro.dto.TopTripDTO;
import org.bus_ticket_pro.repository.StatisticsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StatisticsService {

    private final StatisticsRepository statisticsRepository;

    public StatisticsService(StatisticsRepository statisticsRepository) {
        this.statisticsRepository = statisticsRepository;
    }

    public List<RevenueRouteDTO> getRevenueByRoute() {

        return statisticsRepository.getRevenueByRoute();
    }

    public List<MonthlyRevenueDTO> getMonthlyRevenue() {

        return statisticsRepository.getMonthlyRevenueRaw()
                .stream()
                .map(row -> new MonthlyRevenueDTO(
                        ((Number) row[0]).intValue(),
                        ((Number) row[1]).intValue(),
                        ((Number) row[2]).doubleValue()
                ))
                .collect(Collectors.toList());
    }

    public List<TopTripDTO> getTopTrips() {

        return statisticsRepository.getTopTrips()
                .stream()
                .limit(5)
                .collect(Collectors.toList());
    }

}