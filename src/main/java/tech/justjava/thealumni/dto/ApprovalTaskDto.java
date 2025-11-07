package tech.justjava.thealumni.dto;

public class ApprovalTaskDto {
    private String approvalStatus;
    private String reason;

    // Getters and Setters
    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}