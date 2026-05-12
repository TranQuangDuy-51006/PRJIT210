package org.bus_ticket_pro.controller;

import lombok.RequiredArgsConstructor;
import org.bus_ticket_pro.dto.BookingRequest;
import org.bus_ticket_pro.entity.Seat;
import org.bus_ticket_pro.entity.Ticket;
import org.bus_ticket_pro.entity.Trip;
import org.bus_ticket_pro.entity.User.User;
import org.bus_ticket_pro.repository.SeatRepository;
import org.bus_ticket_pro.service.BookingService;
import org.bus_ticket_pro.service.TripService;
import org.bus_ticket_pro.service.UserService;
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

    private final UserService userService;

    // Trang xác nhận đặt vé
    @GetMapping("/confirm")
    public String confirmBooking(@RequestParam Long tripId,
                                 @RequestParam List<Long> seatIds,
                                 Authentication authentication,
                                 Model model) {

        // Lấy chuyến xe
        Trip trip = tripService.findById(tripId);

        // Lấy danh sách ghế
        List<Seat> selectedSeats =
                seatRepository.findAllById(seatIds);

        // Tổng tiền
        double totalAmount =
                trip.getPrice() * selectedSeats.size();

        // DTO booking
        BookingRequest bookingRequest =
                new BookingRequest();

        bookingRequest.setTripId(tripId);

        bookingRequest.setSeatIds(seatIds);

        // Lấy user đăng nhập
        String username =
                authentication.getName();

        User user =
                userService.findByUsername(username);

        // Đẩy dữ liệu sang view
        model.addAttribute("trip", trip);

        model.addAttribute("selectedSeats", selectedSeats);

        model.addAttribute("totalAmount", totalAmount);

        model.addAttribute("bookingRequest", bookingRequest);

        model.addAttribute("user", user);

        return "booking/confirm";
    }

    // Xử lý xác nhận đặt vé
    @PostMapping("/create")
    public String createBooking(@ModelAttribute BookingRequest req,
                                Authentication authentication,
                                RedirectAttributes ra) {

        try {

            String username =
                    (authentication != null)
                            ? authentication.getName()
                            : "anonymousUser";

            // Tạo booking
            List<Ticket> tickets =
                    bookingService.createBooking(req, username);

            ra.addFlashAttribute(
                    "success",
                    "Đặt vé thành công cho "
                            + tickets.size()
                            + " ghế!"
            );

            // Quay về sơ đồ ghế
            return "redirect:/trips/"
                    + req.getTripId()
                    + "/seats";

        } catch (Exception e) {

            ra.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/trips/"
                    + req.getTripId()
                    + "/seats";
        }
    }
}