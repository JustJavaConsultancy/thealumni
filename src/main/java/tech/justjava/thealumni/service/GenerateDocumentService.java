package tech.justjava.thealumni.service;

import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;

public class GenerateDocumentService implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        // Logic to generate the document
        System.out.println("Document generated for execution: " + execution.getId());
    }
}