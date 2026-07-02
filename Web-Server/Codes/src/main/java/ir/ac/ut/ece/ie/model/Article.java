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
    private int incomingReferenceCount;

    public Article(String title, String summary, String body) {
        this.title = title;
        this.summary = summary;
        this.body = body;
        this.createdAt = LocalDateTime.now();
        this.references = new ArrayList<>();
        this.incomingReferenceCount = 0;
    }

    public String getTitle() { return title; }
    public String getSummary() { return summary; }
    public String getBody() { return body; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<String> getReferences() { return references; }
    public int getIncomingReferenceCount() { return incomingReferenceCount; }

    public void incrementIncomingReferenceCount() {
        this.incomingReferenceCount++;
    }

    public void setIncomingReferenceCount(int count) {
        this.incomingReferenceCount = count;
    }

    public void addReference(String articleTitle) {
        if (!this.references.contains(articleTitle)) {
            this.references.add(articleTitle);
        }
    }

    public String getFormattedCreatedAt() {
        return createdAt.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return title != null && title.equalsIgnoreCase(article.title);
    }

    @Override
    public int hashCode() {
        return title != null ? title.toLowerCase().hashCode() : 0;
    }
}