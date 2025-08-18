package com.Semicolon.pms.dto;

import java.util.Date;

public class IssueReplyDTO {
    private String replyNumber;
    private String issueId;
    private String userId;
    private String replyContent;
    private Date regDate;
    private Date updateDate;
    private String engId;
    private String groupId;

    // Getters and Setters
    public String getReplyNumber() { return replyNumber; }
    public void setReplyNumber(String replyNumber) { this.replyNumber = replyNumber; }
    public String getIssueId() { return issueId; }
    public void setIssueId(String issueId) { this.issueId = issueId; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getReplyContent() { return replyContent; }
    public void setReplyContent(String replyContent) { this.replyContent = replyContent; }
    public Date getRegDate() { return regDate; }
    public void setRegDate(Date regDate) { this.regDate = regDate; }
    public Date getUpdateDate() { return updateDate; }
    public void setUpdateDate(Date updateDate) { this.updateDate = updateDate; }
    public String getEngId() { return engId; }
    public void setEngId(String engId) { this.engId = engId; }
    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
}
