package com.Semicolon.org.dto;

/**
 * 프로젝트 팀원의 정보를 담는 데이터 전송 객체(DTO)입니다.
 * Lombok 어노테이션 대신 필요한 메서드(getter, setter, 생성자 등)를 직접 구현했습니다.
 */
public class MemberDTO {
    // 데이터베이스 컬럼과 매핑될 필드들입니다.
    private int engId;
    private String userId;
    private String memberRole; // 역할 (ex: "PM", "개발자")
    private String gitHubAddress;
    private String major; // 활동분야 (ex: "기획", "프론트엔드")
    private String career;
    private String historyProject;
    private String orId;
    private String status; // 상태 (ex: "active", "away")

    // 기본 생성자
    public MemberDTO() {
    }

    // 모든 필드를 포함하는 생성자 (AllArgsConstructor 대체)
    public MemberDTO(int engId, String userId, String memberRole, String gitHubAddress, String major, String career, String historyProject, String orId, String status) {
        this.engId = engId;
        this.userId = userId;
        this.memberRole = memberRole;
        this.gitHubAddress = gitHubAddress;
        this.major = major;
        this.career = career;
        this.historyProject = historyProject;
        this.orId = orId;
        this.status = status;
    }

    // 컨트롤러의 더미 데이터 생성을 위한 생성자 (일부 필드만 사용)
    public MemberDTO(String userId, String memberRole, String major, String status) {
        this.userId = userId;
        this.memberRole = memberRole;
        this.major = major;
        this.status = status;
    }

    // Getter 메서드
    public int getEngId() { return engId; }
    public String getUserId() { return userId; }
    public String getMemberRole() { return memberRole; }
    public String getGitHubAddress() { return gitHubAddress; }
    public String getMajor() { return major; }
    public String getCareer() { return career; }
    public String getHistoryProject() { return historyProject; }
    public String getOrId() { return orId; }
    public String getStatus() { return status; }

    // Setter 메서드
    public void setEngId(int engId) { this.engId = engId; }
    public void setUserId(String userId) { this.userId = userId; }
    public void setMemberRole(String memberRole) { this.memberRole = memberRole; }
    public void setGitHubAddress(String gitHubAddress) { this.gitHubAddress = gitHubAddress; }
    public void setMajor(String major) { this.major = major; }
    public void setCareer(String career) { this.career = career; }
    public void setHistoryProject(String historyProject) { this.historyProject = historyProject; }
    public void setOrId(String orId) { this.orId = orId; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "MemberDTO{" +
                "engId=" + engId +
                ", userId='" + userId + '\'' +
                ", memberRole='" + memberRole + '\'' +
                ", gitHubAddress='" + gitHubAddress + '\'' +
                ", major='" + major + '\'' +
                ", career='" + career + '\'' +
                ", historyProject='" + historyProject + '\'' +
                ", orId='" + orId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
