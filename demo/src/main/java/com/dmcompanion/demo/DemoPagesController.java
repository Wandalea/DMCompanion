package com.dmcompanion.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoPagesController {

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/generators")
    public String generators() { return "generators"; }
}