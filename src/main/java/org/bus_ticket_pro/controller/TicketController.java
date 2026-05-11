package org.bus_ticket_pro.controller;

import org.bus_ticket_pro.entity.Ticket;
import org.bus_ticket_pro.entity.User.User;
import org.bus_ticket_pro.repository.TicketRepository;
import org.bus_ticket_pro.repository.UserRepository;
import org.bus_ticket_pro.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TicketController {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final BookingService bookingService;

    @GetMapping("/my-tickets")
    public String myTickets(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) return "redirect:/login";

        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        List<Ticket> tickets = ticketRepository.findByUserId(user.getId());
        model.addAttribute("tickets", tickets);
        return "ticket/my-tickets";
    }

    @PostMapping("/my-tickets/{id}/cancel")
    public String cancelTicket(@PathVariable Long id, Authentication authentication, RedirectAttributes ra) {
        try {
            bookingService.cancelTicketByUser(id, authentication.getName());
            ra.addFlashAttribute("success", "Đã hủy vé và giải phóng ghế thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/my-tickets";
    }
}