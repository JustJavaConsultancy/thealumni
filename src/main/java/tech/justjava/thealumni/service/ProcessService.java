package tech.justjava.thealumni.service;

import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProcessService {

    private final RuntimeService runtimeService;
    private final TaskService taskService;

    public ProcessService(RuntimeService runtimeService, TaskService taskService) {
        this.runtimeService = runtimeService;
        this.taskService = taskService;
    }

    public void startProcess(String documentType, String amount) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("documentType", documentType);
        variables.put("amount", amount);

        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("thealumni", variables);
        System.out.println("Process started with ID: " + processInstance.getId());
    }

    public void completePaymentTask(String paymentConfirmation) {
        Task task = taskService.createTaskQuery().taskDefinitionKey("paymentTask").singleResult();
        if (task != null) {
            Map<String, Object> variables = new HashMap<>();
            variables.put("paymentConfirmation", paymentConfirmation);
            taskService.complete(task.getId(), variables);
            System.out.println("Payment task completed for task ID: " + task.getId());
        }
    }

    public void completeApprovalTask(String approvalStatus, String reason) {
        Task task = taskService.createTaskQuery().taskDefinitionKey("approvalTask").singleResult();
        if (task != null) {
            Map<String, Object> variables = new HashMap<>();
            variables.put("approvalStatus", approvalStatus);
            variables.put("reason", reason);
            taskService.complete(task.getId(), variables);
            System.out.println("Approval task completed for task ID: " + task.getId());
        }
    }
}