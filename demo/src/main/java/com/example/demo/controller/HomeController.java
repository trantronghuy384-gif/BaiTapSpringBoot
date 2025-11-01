package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/service")
    public String service() {
        return "service";
    }

    @GetMapping("/project")
    public String project() {
        return "project";
    }

    @GetMapping("/feature")
    public String feature() {
        return "feature";
    }

    @GetMapping("/team")
    public String team() {
        return "team";
    }

    @GetMapping("/testimonial")
    public String testimonial() {
        return "testimonial";
    }

    @GetMapping("/404")
    public String page404() {
        return "404";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

}
