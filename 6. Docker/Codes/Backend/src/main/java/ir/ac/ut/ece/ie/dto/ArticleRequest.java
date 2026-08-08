package ir.ac.ut.ece.ie.dto;

import java.util.List;

public class ArticleRequest {
    private String title;
    private String summary;
    private String body;
    private List<String> references;

    public ArticleRequest() {}

    public ArticleRequest(String title, String summary, String body, List<String> references) {
        this.title = title;
        this.summary = summary;
        this.body = body;
        this.references = references;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public List<String> getReferences() { return references; }
    public void setReferences(List<String> references) { this.references = references; }
}
