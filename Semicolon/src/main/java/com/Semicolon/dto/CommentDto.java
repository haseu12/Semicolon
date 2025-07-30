// CommentDto.java (예상 구조 - 변경 없음)
package com.Semicolon.dto;

public class CommentDto {
    private String author;
    private String time;
    private String content;

    // 생성자
    public CommentDto(String author, String time, String content) {
        this.author = author;
        this.time = time;
        this.content = content;
    }

    // Getter와 Setter (생략)
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}