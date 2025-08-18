package com.Semicolon.org.dto;

import java.util.Date;

public class CreateOrgDTO {
    // DB의 ORGANIZATION 테이블 컬럼에 맞춰 필드 추가 및 수정
    private int orId;
    private String orName;
    private String orCategory;
    private Date orCreateDate;
    private String orIntroduce;
    private String orIsPublic;
    private String memberId;
    private String memberRole;
    private String orProject;
    private String orLinkAddress;
    private String memberStatus;
    private String orManagerId;
    
    // 초대할 멤버 ID 목록
    private String memberInvite; 

    // Getter와 Setter 메소드
    public int getOrId() {
        return orId;
    }

    public void setOrId(int orId) {
        this.orId = orId;
    }

    public String getOrName() {
        return orName;
    }

    public void setOrName(String orName) {
        this.orName = orName;
    }

    public String getOrCategory() {
        return orCategory;
    }

    public void setOrCategory(String orCategory) {
        this.orCategory = orCategory;
    }

    public Date getOrCreateDate() {
        return orCreateDate;
    }

    public void setOrCreateDate(Date orCreateDate) {
        this.orCreateDate = orCreateDate;
    }

    public String getOrIntroduce() {
        return orIntroduce;
    }

    public void setOrIntroduce(String orIntroduce) {
        this.orIntroduce = orIntroduce;
    }

    public String getOrIsPublic() {
        return orIsPublic;
    }

    public void setOrIsPublic(String orIsPublic) {
        this.orIsPublic = orIsPublic;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getMemberRole() {
        return memberRole;
    }

    public void setMemberRole(String memberRole) {
        this.memberRole = memberRole;
    }

    public String getOrProject() {
        return orProject;
    }

    public void setOrProject(String orProject) {
        this.orProject = orProject;
    }

    public String getOrLinkAddress() {
        return orLinkAddress;
    }

    public void setOrLinkAddress(String orLinkAddress) {
        this.orLinkAddress = orLinkAddress;
    }

    public String getMemberStatus() {
        return memberStatus;
    }

    public void setMemberStatus(String memberStatus) {
        this.memberStatus = memberStatus;
    }

    public String getOrManagerId() {
        return orManagerId;
    }

    public void setOrManagerId(String orManagerId) {
        this.orManagerId = orManagerId;
    }

    public String getMemberInvite() {
        return memberInvite;
    }

    public void setMemberInvite(String memberInvite) {
        this.memberInvite = memberInvite;
    }
}
