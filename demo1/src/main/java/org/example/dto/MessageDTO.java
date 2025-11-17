package org.example.dto;

public class MessageDTO {
    private String user;
    private String content;
    private long timestamp;

    // Cần constructor không tham số cho JSON Deserialization
    public MessageDTO() {
    }

    public MessageDTO(String user, String content, long timestamp) {
        this.user = user;
        this.content = content;
        this.timestamp = timestamp;
    }

    // Getters and Setters ...

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "MessageDTO{" +
                "user='" + user + '\'' +
                ", content='" + content + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}