package com.example.lab5crm.controller;

import com.example.lab5crm.model.ApplicationRequest;
import com.example.lab5crm.model.Course;
import com.example.lab5crm.model.Operator;
import com.example.lab5crm.service.ApplicationRequestService;
import com.example.lab5crm.service.CourseService;
import com.example.lab5crm.service.OperatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Controller
@RequestMapping("/requests")
public class RequestController {
    private final ApplicationRequestService requestService;
    private final OperatorService operatorService;
    private final CourseService courseService;
    public RequestController(ApplicationRequestService requestService, OperatorService operatorService, CourseService courseService) {
        this.requestService = requestService;
        this.operatorService = operatorService;
        this.courseService = courseService;
    }
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        model.addAttribute("operators", operatorService.findAll());
        model.addAttribute("courses", courseService.findAll());
        return "requests/form";
    }
    @PostMapping
    public String create(@ModelAttribute ApplicationRequest request, @RequestParam(required = false) Long[] courseIds, RedirectAttributes attrs) {
        if (courseIds != null) {
            Set<Course> set = new HashSet<>();
            for (Long id : courseIds) {
                courseService.findById(id).ifPresent(set::add);
            }
            request.setCourses(set);
        }
        requestService.save(request);
        attrs.addFlashAttribute("success", "Application created");
        return "redirect:/applications";
    }
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model, RedirectAttributes attrs) {
        Optional<ApplicationRequest> opt = requestService.findById(id);
        if (opt.isEmpty()) {
            attrs.addFlashAttribute("error", "Request not found");
            return "redirect:/applications";
        }
        model.addAttribute("app", opt.get());
        return "requests/detail";
    }
    @PostMapping("/{id}/process")
    public String process(@PathVariable Long id, RedirectAttributes attrs) {
        Optional<ApplicationRequest> opt = requestService.findById(id);
        if (opt.isPresent()) {
            ApplicationRequest r = opt.get();
            r.setHandled(true);
            requestService.save(r);
            attrs.addFlashAttribute("success", "Request processed");
        } else {
            attrs.addFlashAttribute("error", "Request not found");
        }
        return "redirect:/applications";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes attrs) {
        requestService.deleteById(id);
        attrs.addFlashAttribute("success", "Deleted");
        return "redirect:/applications";
    }

    @GetMapping("/new-list")
    public String newList(Model model) {
        model.addAttribute("requests", requestService.findByHandled(false));
        return "requests/list";
    }
    @GetMapping("/processed-list")
    public String processedList(Model model) {
        model.addAttribute("requests", requestService.findByHandled(true));
        return "requests/list";
    }
}
