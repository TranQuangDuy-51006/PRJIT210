package org.bus_ticket_pro.controller.admin;

import org.bus_ticket_pro.service.StatisticsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    // ================= ROUTE REVENUE =================

    @GetMapping("/admin/statistics/routes")
    public String revenueByRoute(Model model) {

        model.addAttribute(
                "revenues",
                statisticsService.getRevenueByRoute()
        );

        return "admin/revenue-route";
    }

    // ================= MONTHLY REVENUE =================

    @GetMapping("/admin/statistics/monthly")
    public String monthlyRevenue(Model model) {

        model.addAttribute(
                "monthlyRevenues",
                statisticsService.getMonthlyRevenue()
        );

        return "admin/monthly-revenue";
    }

    // ================= TOP TRIPS =================

    @GetMapping("/admin/statistics/top-trips")
    public String topTrips(Model model) {

        model.addAttribute(
                "topTrips",
                statisticsService.getTopTrips()
        );

        return "admin/top-trips";
    }

}