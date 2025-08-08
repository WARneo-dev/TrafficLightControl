package com.example.traffic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        return "dashboard";
    }
}
