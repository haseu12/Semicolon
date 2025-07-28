package com.Semicolon.dto; // DTO 패키지명에 맞게 수정

// 실제 프로젝트에 맞게 수정 필요
public class CommentDto { // public으로 선언해야 다른 패키지에서 접근 가능
    private String author;
    private String time;
    private String content;

    public CommentDto(String author, String time, String content) {
        this.author = author;
        this.time = time;
        this.content = content;
    }

    // Getter
    public String getAuthor() { return author; }
    public String getTime() { return time; }
    public String getContent() { return content; }

    // Setter (필요 시 추가)
    public void setAuthor(String author) { this.author = author; }
    public void setTime(String time) { this.time = time; }
    public void setContent(String content) { this.content = content; }
}