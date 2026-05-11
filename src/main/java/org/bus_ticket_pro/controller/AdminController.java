package org.bus_ticket_pro.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.bus_ticket_pro.entity.Bus;
import org.bus_ticket_pro.service.BusService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final BusService busService;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    // CRUD BUS
    @GetMapping("/buses")
    public String listBuses(Model model) {
        model.addAttribute("buses", busService.findAll());
        return "admin/buses";
    }

    @GetMapping("/buses/new")
    public String newBusForm(Model model) {
        model.addAttribute("bus", new Bus());
        return "admin/bus-form";
    }

    @PostMapping("/buses")
    public String saveBus(@Valid @ModelAttribute("bus") Bus bus, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "admin/bus-form";
        }
        try {
            busService.save(bus);
            ra.addFlashAttribute("success", "Thêm xe thành công!");
            return "redirect:/admin/buses";
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/admin/buses/new";
        }
    }

    @GetMapping("/buses/edit/{id}")
    public String editBus(@PathVariable Long id, Model model) {
        model.addAttribute("bus", busService.findById(id));
        return "admin/bus-form";
    }

    @PostMapping("/buses/{id}")
    public String updateBus(@PathVariable Long id, @Valid @ModelAttribute("bus") Bus bus, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "admin/bus-form";
        }
        try {
            bus.setId(id);
            busService.save(bus);
            ra.addFlashAttribute("success", "Cập nhật xe thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/buses";
    }

    @PostMapping("/buses/delete/{id}")
    public String deleteBus(@PathVariable Long id, RedirectAttributes ra) {
        try {
            busService.deleteById(id);
            ra.addFlashAttribute("success", "Xóa xe thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Không thể xóa xe này!");
        }
        return "redirect:/admin/buses";
    }
}