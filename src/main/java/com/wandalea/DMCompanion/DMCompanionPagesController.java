package com.wandalea.DMCompanion;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DMCompanionPagesController {

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/generators")
    public String generators() { return "generators"; }

    @GetMapping("/die-roller")
    public String dieRoller() { return "die-roller"; }
}