package com.example.lab5crm.controller;

import com.example.lab5crm.model.Operator;
import com.example.lab5crm.service.OperatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/operators")
public class OperatorController {
    private final OperatorService operatorService;
    public OperatorController(OperatorService operatorService) { this.operatorService = operatorService; }
    @GetMapping
    public String index(Model model) {
        model.addAttribute("operators", operatorService.findAll());
        return "operators/index";
    }
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("operator", new Operator());
        return "operators/form";
    }
    @PostMapping
    public String create(@ModelAttribute Operator operator, RedirectAttributes attrs) {
        operatorService.save(operator);
        attrs.addFlashAttribute("success", "Operator saved");
        return "redirect:/operators";
    }
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes attrs) {
        operatorService.deleteById(id);
        attrs.addFlashAttribute("success", "Deleted");
        return "redirect:/operators";
    }
}
