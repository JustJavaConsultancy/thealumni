package tech.justjava.thealumni.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tech.justjava.thealumni.service.ProcessService;

@Controller
public class PaymentTaskController {

    private final ProcessService processService;

    public PaymentTaskController(ProcessService processService) {
        this.processService = processService;
    }

    @GetMapping("/payment")
    public String showPaymentForm() {
        return "paymentTask";
    }

    @PostMapping("/payment")
    public String completePaymentTask(@RequestParam String paymentConfirmation) {
        processService.completePaymentTask(paymentConfirmation);
        return "redirect:/approval";
    }
}