package org.bus_ticket_pro.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.bus_ticket_pro.dto.RegisterRequest;
import org.bus_ticket_pro.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/register")
    public String registerForm(Model model) {

        // tránh bị ghi đè khi validation lỗi
        if (!model.containsAttribute("registerRequest")) {
            model.addAttribute("registerRequest", new RegisterRequest());
        }

        return "auth/register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("registerRequest") RegisterRequest req,
            BindingResult result,
            Model model,
            RedirectAttributes ra
    ) {

        // validation lỗi
        if (result.hasErrors()) {
            return "auth/register";
        }

        try {

            userService.register(req);

            ra.addFlashAttribute(
                    "success",
                    "Đăng ký thành công! Vui lòng đăng nhập."
            );

            return "redirect:/login";

        } catch (Exception e) {

            model.addAttribute("error", e.getMessage());

            return "auth/register";
        }
    }

    @GetMapping("/login")
    public String loginForm() {
        return "auth/login";
    }

    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }
}