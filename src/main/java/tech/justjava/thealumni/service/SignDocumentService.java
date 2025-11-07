package tech.justjava.thealumni.service;

import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;

public class SignDocumentService implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        // Logic to sign the document
        System.out.println("Document signed for execution: " + execution.getId());
    }
}