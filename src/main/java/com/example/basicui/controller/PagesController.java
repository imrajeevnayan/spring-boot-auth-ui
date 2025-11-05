package com.example.basicui.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PagesController {
    @GetMapping("/")
    public String home(){
        return "index";
    }
    @GetMapping("/private")
    public String privatepage() {
        return "private";
    }
}
