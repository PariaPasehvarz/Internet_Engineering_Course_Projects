package ir.ac.ut.ece.ie.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Article {
    private String title;
    private String summary;
    private String body;
    private LocalDateTime createdAt;
    private List<String> references;

    public Article() {
        this.createdAt = LocalDateTime.now();
        this.references = new ArrayList<>();
    }

    public Article(String title, String summary, String body) {
        this();
        this.title = title;
        this.summary = summary;
        this.body = body;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<String> getReferences() { return references; }
    public void setReferences(List<String> references) { this.references = references; }
}