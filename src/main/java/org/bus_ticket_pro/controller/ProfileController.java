package org.bus_ticket_pro.controller;

import org.bus_ticket_pro.entity.User.User;
import org.bus_ticket_pro.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public String viewProfile(Authentication auth, Model model) {

        User user = profileService.getCurrentUser(auth.getName());

        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/update")
    public String updateProfile(@RequestParam String fullName,
                                @RequestParam String phone,
                                @RequestParam String email,
                                Authentication auth,
                                RedirectAttributes ra) {

        profileService.updateProfile(auth.getName(), fullName, phone, email);

        ra.addFlashAttribute("success", "Cập nhật hồ sơ thành công!");
        return "redirect:/profile";
    }
}