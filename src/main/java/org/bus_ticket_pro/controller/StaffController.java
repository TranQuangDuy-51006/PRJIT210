package org.bus_ticket_pro.controller;

import lombok.RequiredArgsConstructor;
import org.bus_ticket_pro.entity.TicketStatus;
import org.bus_ticket_pro.repository.TicketRepository;
import org.bus_ticket_pro.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final TicketRepository ticketRepository;
    private final BookingService bookingService;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "staff/dashboard";
    }

    // --- ĐÃ ĐỔI LINK TẠI ĐÂY ---
    @GetMapping("/pending-tickets")
    public String listPendingTickets(Model model) {
        model.addAttribute("pendingTickets", ticketRepository.findByStatus(TicketStatus.PENDING));
        return "staff/ticket-manage";
    }

    @PostMapping("/tickets/{id}/confirm")
    public String confirmPayment(@PathVariable Long id, RedirectAttributes ra) {
        try {
            bookingService.confirmPayment(id);
            ra.addFlashAttribute("success", "Xác nhận thanh toán thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        // Redirect về link mới
        return "redirect:/staff/pending-tickets";
    }

    @PostMapping("/tickets/{id}/cancel")
    public String cancelTicket(@PathVariable Long id, RedirectAttributes ra) {
        try {
            bookingService.cancelTicket(id);
            ra.addFlashAttribute("success", "Đã hủy vé và giải phóng ghế!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        // Redirect về link mới
        return "redirect:/staff/pending-tickets";
    }
}