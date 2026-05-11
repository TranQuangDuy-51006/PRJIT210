package org.bus_ticket_pro.service;

import org.bus_ticket_pro.dto.TripSearchRequest;
import org.bus_ticket_pro.entity.Trip;
import org.bus_ticket_pro.repository.TripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TripService {

    private final TripRepository tripRepository;

    public List<Trip> searchTrips(TripSearchRequest req) {
        return tripRepository.searchTrips(req.getFromLocationId(),
                req.getToLocationId(),
                req.getDepartureDate());
    }

    public Trip findById(Long id) {
        return tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyến xe"));
    }
}