package tech.justjava.thealumni.service;

import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;

public class SendNotificationService implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        // Logic to send notification
        System.out.println("Notification sent for execution: " + execution.getId());
    }
}