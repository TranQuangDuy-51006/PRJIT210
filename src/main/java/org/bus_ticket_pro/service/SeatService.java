package org.bus_ticket_pro.service;

import org.bus_ticket_pro.dto.SeatDTO;
import org.bus_ticket_pro.entity.Seat;
import org.bus_ticket_pro.entity.SeatStatus;
import org.bus_ticket_pro.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;

    public List<SeatDTO> getSeatsByTrip(Long tripId) {
        List<Seat> seats = seatRepository.findByTripId(tripId);

        return seats.stream().map(seat -> {
            SeatDTO dto = new SeatDTO();
            dto.setId(seat.getId());
            dto.setSeatNumber(seat.getSeatNumber());
            dto.setStatus(seat.getStatus().name());
            dto.setAvailable(seat.getStatus() == SeatStatus.AVAILABLE);
            return dto;
        }).collect(Collectors.toList());
    }
}