package com.Semicolon.dto; // DTO 패키지명에 맞게 수정

import java.util.List;

// 실제 프로젝트에 맞게 수정 필요
public class IssueDto { // public으로 선언해야 다른 패키지에서 접근 가능
    private String issueId;
    private String issueName;
    private String status;
    private String urgency;
    private String taskName;
    private String issueContent;
    private List<CommentDto> comments;

    // 생성자
    public IssueDto(String issueId, String issueName, String status, String urgency, String taskName, String issueContent, List<CommentDto> comments) {
        this.issueId = issueId;
        this.issueName = issueName;
        this.status = status;
        this.urgency = urgency;
        this.taskName = taskName;
        this.issueContent = issueContent;
        this.comments = comments;
    }

    // Getter
    public String getIssueId() { return issueId; }
    public String getIssueName() { return issueName; }
    public String getStatus() { return status; }
    public String getUrgency() { return urgency; }
    public String getTaskName() { return taskName; }
    public String getIssueContent() { return issueContent; }
    public List<CommentDto> getComments() { return comments; }

    // Setter (필요 시 추가)
    public void setIssueId(String issueId) { this.issueId = issueId; }
    public void setIssueName(String issueName) { this.issueName = issueName; }
    public void setStatus(String status) { this.status = status; }
    public void setUrgency(String urgency) { this.urgency = urgency; }
    public void setTaskName(String taskName) { this.taskName = taskName; }
    public void setIssueContent(String issueContent) { this.issueContent = issueContent; }
    public void setComments(List<CommentDto> comments) { this.comments = comments; }
}