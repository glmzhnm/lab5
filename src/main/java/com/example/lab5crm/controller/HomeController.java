package com.example.lab5crm.controller;

import com.example.lab5crm.service.ApplicationRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
    private final ApplicationRequestService requestService;
    public HomeController(ApplicationRequestService requestService) { this.requestService = requestService; }
    @GetMapping({"/", "/applications"})
    public String index(Model model) {
        model.addAttribute("requests", requestService.findAll());
        model.addAttribute("newCount", requestService.findByHandled(false).size());
        model.addAttribute("processedCount", requestService.findByHandled(true).size());
        return "index";
    }
}
