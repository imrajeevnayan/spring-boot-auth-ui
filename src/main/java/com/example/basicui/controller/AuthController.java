package com.example.basicui.controller;

import com.example.basicui.model.AppUser;
import com.example.basicui.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class  AuthController {
    private final AppUserRepository repo;
    private final PasswordEncoder encoder;

    public AuthController(AppUserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @GetMapping("/register")
    public String showRegForm(Model model) {
        model.addAttribute("user", new AppUser());
        return "register";
    }

    /* handle submission */
    @PostMapping("/register")
    public String submitReg(AppUser user) {
        if (repo.findByUsername(user.getUsername()).isPresent()) {
            return "redirect:/register?error";   // quick duplicate check
        }
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
        return "redirect:/login?registered";   // go to login after success
    }

    /* show custom login page */
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
