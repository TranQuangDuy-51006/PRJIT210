package org.bus_ticket_pro.controller;

import org.bus_ticket_pro.dto.TripSearchRequest;
import org.bus_ticket_pro.entity.Trip;
import org.bus_ticket_pro.service.SeatService;
import org.bus_ticket_pro.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;
    private final SeatService seatService;

    @GetMapping("/search")
    public String searchForm(Model model) {
        model.addAttribute("searchRequest", new TripSearchRequest());
        return "trip/search";
    }

    @PostMapping("/search")
    public String search(@ModelAttribute TripSearchRequest req, Model model) {
        List<Trip> trips = tripService.searchTrips(req);
        model.addAttribute("trips", trips);
        model.addAttribute("searchRequest", req);
        return "trip/search";
    }

    @GetMapping("/{id}/seats")
    public String showSeatMap(@PathVariable Long id, Model model) {
        Trip trip = tripService.findById(id);
        var seats = seatService.getSeatsByTrip(id);

        model.addAttribute("trip", trip);
        model.addAttribute("seats", seats);
        return "trip/seat-map";
    }
}