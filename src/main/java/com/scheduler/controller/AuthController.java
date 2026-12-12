
package com.scheduler.controller;

import com.scheduler.model.User;
import com.scheduler.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute User user,
            Model model) {

        if (userService.getAllUsers().stream()
                .anyMatch(u ->
                    u.getUsername().equalsIgnoreCase(user.getUsername())
                    || u.getEmail().equalsIgnoreCase(user.getEmail()))) {

            model.addAttribute(
                "error",
                "Username or email already exists"
            );

            return "register";
        }

        user.setRole("VIEWER");
        userService.registerUser(user);

        return "redirect:/login?registered";
    }
}
