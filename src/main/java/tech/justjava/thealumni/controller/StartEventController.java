package tech.justjava.thealumni.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tech.justjava.thealumni.service.ProcessService;

@Controller
public class StartEventController {

    private final ProcessService processService;

    public StartEventController(ProcessService processService) {
        this.processService = processService;
    }

    @GetMapping("/start")
    public String showStartForm() {
        return "startEvent";
    }

    @PostMapping("/start")
    public String startProcess(@RequestParam String documentType,
                             @RequestParam String amount) {
        processService.startProcess(documentType, amount);
        return "redirect:/payment";
    }
}