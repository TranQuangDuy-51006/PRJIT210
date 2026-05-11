package org.bus_ticket_pro.service;

import org.bus_ticket_pro.dto.BookingRequest;
import org.bus_ticket_pro.entity.*;
import org.bus_ticket_pro.entity.User.User;
import org.bus_ticket_pro.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final TicketRepository ticketRepository;
    private final SeatRepository seatRepository;
    private final TripRepository tripRepository;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public List<Ticket> createBooking(BookingRequest req, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        List<Seat> seats = seatRepository.findAllById(req.getSeatIds());
        if (seats.isEmpty()) throw new RuntimeException("Danh sách ghế trống!");

        for (Seat seat : seats) {
            if (seat.getStatus() != SeatStatus.AVAILABLE) {
                throw new RuntimeException("Ghế " + seat.getSeatNumber() + " đã có người đặt trước!");
            }
            seat.setStatus(SeatStatus.PENDING);
        }
        seatRepository.saveAll(seats);

        Trip trip = tripRepository.findById(req.getTripId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyến xe"));

        List<Ticket> savedTickets = new ArrayList<>();
        for (Seat seat : seats) {
            Ticket ticket = new Ticket();
            ticket.setTicketCode("T-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            ticket.setUser(user);
            ticket.setTrip(trip);
            ticket.setSeat(seat);
            ticket.setFullName(req.getFullName());
            ticket.setPhone(req.getPhone());
            ticket.setTotalAmount(trip.getPrice());
            ticket.setStatus(TicketStatus.PENDING);
            ticket.setBookingTime(LocalDateTime.now());
            savedTickets.add(ticketRepository.save(ticket));
        }
        return savedTickets;
    }

    @Transactional(rollbackFor = Exception.class)
    public void confirmPayment(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new RuntimeException("Không tìm thấy vé"));
        if (ticket.getStatus() != TicketStatus.PENDING) throw new RuntimeException("Vé không ở trạng thái chờ thanh toán!");
        ticket.setStatus(TicketStatus.PAID);
        ticket.getSeat().setStatus(SeatStatus.BOOKED);
        ticketRepository.save(ticket);
    }

    // Dành cho nhân viên (không check 12h)
    @Transactional(rollbackFor = Exception.class)
    public void cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new RuntimeException("Không tìm thấy vé"));
        ticket.setStatus(TicketStatus.CANCELLED);
        ticket.getSeat().setStatus(SeatStatus.AVAILABLE);
        ticketRepository.save(ticket);
    }

    /**
     * CORE-09: Hành khách chủ động hủy vé trước 12 tiếng
     */
    @Transactional(rollbackFor = Exception.class)
    public void cancelTicketByUser(Long ticketId, String username) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vé"));

        // Kiểm tra quyền sở hữu
        if (!ticket.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Bạn không có quyền hủy vé này!");
        }

        // Kiểm tra điều kiện thời gian (12 tiếng trước khởi hành)
        Trip trip = ticket.getTrip();
        LocalDateTime departureTime = LocalDateTime.of(trip.getDepartureDate(), trip.getDepartureTime());
        if (LocalDateTime.now().isAfter(departureTime.minusHours(12))) {
            throw new RuntimeException("Chỉ được hủy vé trước giờ khởi hành ít nhất 12 tiếng!");
        }

        ticket.setStatus(TicketStatus.CANCELLED);
        ticket.getSeat().setStatus(SeatStatus.AVAILABLE); // GIẢI PHÓNG GHẾ
        ticketRepository.save(ticket);
    }
}