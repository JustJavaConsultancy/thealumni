package tech.justjava.thealumni.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tech.justjava.thealumni.service.ProcessService;

@Controller
public class ApprovalTaskController {

    private final ProcessService processService;

    public ApprovalTaskController(ProcessService processService) {
        this.processService = processService;
    }

    @GetMapping("/approval")
    public String showApprovalForm() {
        return "approvalTask";
    }

    @PostMapping("/approval")
    public String completeApprovalTask(@RequestParam String approvalStatus,
                                      @RequestParam(required = false) String reason) {
        processService.completeApprovalTask(approvalStatus, reason);
        return "redirect:/";
    }
}