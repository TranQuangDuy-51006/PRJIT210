package org.bus_ticket_pro.controller;

import org.bus_ticket_pro.dto.BookingRequest;
import org.bus_ticket_pro.entity.Seat;
import org.bus_ticket_pro.entity.Ticket;
import org.bus_ticket_pro.entity.Trip;
import org.bus_ticket_pro.repository.SeatRepository;
import org.bus_ticket_pro.service.BookingService;
import org.bus_ticket_pro.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final TripService tripService;
    private final SeatRepository seatRepository;

    // Trang xác nhận đặt vé (Lấy dữ liệu từ URL ?tripId=...&seatIds=...)
    @GetMapping("/confirm")
    public String confirmBooking(@RequestParam Long tripId,
                                 @RequestParam List<Long> seatIds,
                                 Model model) {

        Trip trip = tripService.findById(tripId);
        List<Seat> selectedSeats = seatRepository.findAllById(seatIds);

        double totalAmount = trip.getPrice() * selectedSeats.size();

        BookingRequest bookingRequest = new BookingRequest();
        bookingRequest.setTripId(tripId);
        bookingRequest.setSeatIds(seatIds);

        model.addAttribute("trip", trip);
        model.addAttribute("selectedSeats", selectedSeats);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("bookingRequest", bookingRequest);

        return "booking/confirm";
    }

    // Xử lý nút "Xác nhận đặt vé" từ form
    @PostMapping("/create")
    public String createBooking(@ModelAttribute BookingRequest req,
                                Authentication authentication,
                                RedirectAttributes ra) {

        try {
            String username = (authentication != null) ? authentication.getName() : "anonymousUser";

            // Service sẽ trả về danh sách các vé đã tạo
            List<Ticket> tickets = bookingService.createBooking(req, username);

            ra.addFlashAttribute("success", "Đặt vé thành công cho " + tickets.size() + " ghế!");

            // Redirect về trang sơ đồ ghế để thấy trạng thái PENDING (Màu vàng)
            return "redirect:/trips/" + req.getTripId() + "/seats";

        } catch (Exception e) {
            // Nếu có lỗi tranh chấp ghế, báo lỗi và đẩy về trang sơ đồ ghế
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/trips/" + req.getTripId() + "/seats";
        }
    }
}