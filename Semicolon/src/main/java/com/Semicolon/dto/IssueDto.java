// IssueDto.java (예상 구조 - 변경 없음)
package com.Semicolon.dto;

import java.util.List;

public class IssueDto {
	private String issueId;
	private String issueName;
	private String status; // '진행 중', '완료', '검토 중', '대기 중'
	private String urgency; // 'Critical', 'High', 'Moderate', 'Minor'
	private String taskName;
	private String issueContent;
	private List<CommentDto> comments;
	private String taskId; // 일감 ID (링크 이동 시 식별자용)
	// 생성자

	public IssueDto(String issueId, String issueName, String status, String urgency,
            String taskName, String issueContent, List<CommentDto> comments, String taskId) {
this.issueId = issueId;
this.issueName = issueName;
this.status = status;
this.urgency = urgency;
this.taskName = taskName;
this.issueContent = issueContent;
this.comments = comments;
this.taskId = taskId;
}

	// Getter와 Setter (생략)
	public String getIssueId() {
		return issueId;
	}

	public void setIssueId(String issueId) {
		this.issueId = issueId;
	}

	public String getIssueName() {
		return issueName;
	}

	public void setIssueName(String issueName) {
		this.issueName = issueName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUrgency() {
		return urgency;
	}

	public void setUrgency(String urgency) {
		this.urgency = urgency;
	}

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public String getIssueContent() {
		return issueContent;
	}

	public void setIssueContent(String issueContent) {
		this.issueContent = issueContent;
	}

	public List<CommentDto> getComments() {
		return comments;
	}

	public void setComments(List<CommentDto> comments) {
		this.comments = comments;
	}

	// taskId에 대한 Getter 및 Setter (필수)
	public String getTaskId() {
		return taskId;
	}

	public void setTaskId(String taskId) {
		this.taskId = taskId;
	}
}