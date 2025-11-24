package com.ApplicationStructure.ApplicationStructure.controller;

import com.ApplicationStructure.ApplicationStructure.entity.User;
import com.ApplicationStructure.ApplicationStructure.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";   // views/login.html
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";  // views/signup.html
    }

    @PostMapping("/signup")
    public String handleSignup(@ModelAttribute("user") User user,
                               Model model) {

        if (userRepository.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email already registered");
            return "signup";
        }

        String encoded = passwordEncoder.encode(user.getPassword());
        user.setPassword(encoded);

        userRepository.save(user);

        // after signup, redirect to login
        return "redirect:/login?registered=true";
    }
}
