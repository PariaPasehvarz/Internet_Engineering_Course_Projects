package ir.ac.ut.ece.ie.dynamiccontentserver;

import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class Search {
    public byte[] pageBody(Map<String, String> params) {
        String query = params.getOrDefault("q", "");
        StringBuilder html = new StringBuilder();

        html.append("<html><head>")
                .append("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">")
                .append("<title>Search Results</title></head><body class=\"bg-light\">")
                .append("<div class=\"container mt-5 py-4 bg-white shadow-sm rounded\">")
                .append("<div class=\"d-flex justify-content-between align-items-center mb-4\">")
                .append("<h2>Results for: <span class=\"text-primary\">").append(query).append("</span></h2>")
                .append("<a href=\"Home\" class=\"btn btn-outline-secondary\">Back to Home</a>")
                .append("</div>");

        List<Article> results = ArticleRepository.search(query);

        if (results.isEmpty()) {
            html.append("<div class=\"alert alert-warning text-center py-5\">")
                    .append("<h4>No articles found!</h4>")
                    .append("<p>Try different keywords or check for typos.</p></div>");
        } else {
            html.append("<div class=\"list-group\">");
            for (Article article : results) {
                try {
                    String encodedTitle = URLEncoder.encode(article.getTitle(), StandardCharsets.UTF_8.name());

                    html.append("<a href=\"ArticleDetail?title=").append(encodedTitle)
                            .append("\" class=\"list-group-item list-group-item-action mb-3 border shadow-sm p-3\">")
                            .append("<div class=\"d-flex w-100 justify-content-between align-items-center\">")
                            .append("<h5 class=\"mb-1 text-primary\">").append(article.getTitle()).append("</h5>")
                            .append("<span class=\"badge bg-info text-dark\">")
                            .append(article.getReferences().size()).append(" Refs</span>")
                            .append("</div>")
                            .append("<p class=\"mb-1 text-secondary\">").append(article.getSummary()).append("</p>")
                            .append("<small class=\"text-muted\">Published: ").append(article.getCreatedAt().toLocalDate()).append("</small>")
                            .append("</a>");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            html.append("</div>");
        }

        html.append("</div></body></html>");
        return html.toString().getBytes();
    }
}