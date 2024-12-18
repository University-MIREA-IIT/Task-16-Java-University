package com.example.task16javauniversity.controller;

import com.example.task16javauniversity.model.User;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;


@Controller
public class AuthController {
    private User registeredUser;

    private boolean isAuthenticated = false;

    @GetMapping("/")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password, Model model) {
        if (username.isEmpty() || password.isEmpty()) {
            model.addAttribute("error", "Имя пользователя и пароль не должны быть пустыми!");
            return "register";
        }
        registeredUser = new User(username, password);

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, Model model) {
        if (registeredUser == null ||
                !registeredUser.getUsername().equals(username) ||
                !registeredUser.getPassword().equals(password)) {
            model.addAttribute("error", "Неверное имя пользователя или пароль!");

            return "login";
        }

        isAuthenticated = true;

        return "redirect:/home";
    }

    @GetMapping("/home")
    public String showHomePage(Model model) {
        if (!isAuthenticated) {
            return "redirect:/login";
        }

        model.addAttribute("username", registeredUser.getUsername());
        model.addAttribute("reviews", registeredUser.getReviews());

        return "home";
    }

    @PostMapping("/home")
    public String home(@RequestParam String review, Model model) {
        if (!isAuthenticated) {
            return "redirect:/login";
        }

        registeredUser.addReview(review);

        model.addAttribute("username", registeredUser.getUsername());
        model.addAttribute("reviews", registeredUser.getReviews());

        return "redirect:/home";
    }
}
