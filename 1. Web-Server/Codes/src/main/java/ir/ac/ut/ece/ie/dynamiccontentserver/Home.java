package ir.ac.ut.ece.ie.dynamiccontentserver;

import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

public class Home {

    public byte[] pageBody(Map<String, String> params) {
        StringBuilder html = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");

        html.append("<html><head>")
                .append("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">")
                .append("<style>")
                .append("body { background-color: #f8f9fa; }")
                .append(".article-card { transition: transform 0.2s; border: none; border-radius: 15px; }")
                .append(".article-card:hover { transform: translateY(-5px); box-shadow: 0 10px 20px rgba(0,0,0,0.1) !important; }")
                .append(".hero-section { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 60px 0; margin-bottom: 40px; border-radius: 0 0 30px 30px; }")
                .append("</style>")
                .append("<title>Article Hub</title></head><body>");

        html.append("<nav class=\"navbar navbar-expand-lg navbar-dark bg-dark shadow-sm\">")
                .append("<div class=\"container\">")
                .append("<a class=\"navbar-brand fw-bold\" href=\"Home\">ArticleHub</a>")
                .append("<div class=\"navbar-nav ms-auto\">")
                .append("<a class=\"btn btn-primary btn-sm\" href=\"AddArticle\">+ Write Article</a>")
                .append("</div></div></nav>");

        html.append("<div class=\"hero-section shadow\">")
                .append("<div class=\"container text-center\">")
                .append("<h1 class=\"display-4 fw-bold\">Explore Scientific Insights</h1>")
                .append("<p class=\"lead mb-4\">Search through thousands of research summaries and articles.</p>")
                .append("<div class=\"row justify-content-center\">")
                .append("<div class=\"col-md-8\">")
                .append("<form action=\"Search\" method=\"GET\" class=\"d-flex px-2\">")
                .append("<input class=\"form-control form-control-lg me-2 shadow-sm\" type=\"search\" name=\"q\" placeholder=\"What are you looking for?\">")
                .append("<button class=\"btn btn-warning btn-lg px-4 shadow\" type=\"submit\">Search</button>")
                .append("</form></div></div></div></div>");

        html.append("<div class=\"container\">");

        List<Article> articles = ArticleRepository.getAllArticles();

        if (articles.isEmpty()) {
            html.append("<div class=\"text-center py-5\">")
                    .append("<img src=\"https://via.placeholder.com/120x120/6c757d/ffffff?text=\" width=\"120\" class=\"mb-3 opacity-50\" alt=\"No articles\">")
                    .append("<h3 class=\"text-muted mt-3\">No articles yet. Start the journey!</h3>")
                    .append("<p class=\"text-muted\">Be the first to publish an article on ArticleHub.</p>")
                    .append("<a href=\"AddArticle\" class=\"btn btn-primary btn-lg mt-3 rounded-pill\">Create First Article</a>")
                    .append("</div>");
        } else {
            html.append("<div class=\"row row-cols-1 row-cols-md-3 g-4\">");
            for (Article article : articles) {
                try {
                    String encodedTitle = URLEncoder.encode(article.getTitle(), StandardCharsets.UTF_8.name());
                    String formattedDate = article.getCreatedAt().format(formatter);

                    html.append("<div class=\"col\">")
                            .append("<div class=\"card h-100 shadow-sm article-card\">")
                            .append("<div class=\"card-body\">")
                            .append("<div class=\"d-flex justify-content-between mb-2\">")
                            .append("<span class=\"badge bg-info-subtle text-info border border-info\">Science</span>")
                            .append("<small class=\"text-muted\">").append(formattedDate).append("</small>")
                            .append("</div>")
                            .append("<h5 class=\"card-title fw-bold\">").append(article.getTitle()).append("</h5>")
                            .append("<p class=\"card-text text-secondary\" style=\"display: -webkit-box; -webkit-line-clamp: 3; -webkit-box-orient: vertical; overflow: hidden;\">")
                            .append(article.getSummary()).append("</p>")
                            .append("</div>")
                            .append("<div class=\"card-footer bg-transparent border-0 pb-3\">")
                            .append("<hr>")
                            .append("<div class=\"d-flex justify-content-between align-items-center\">")
                            .append("<a href=\"ArticleDetail?title=").append(encodedTitle).append("\" class=\"btn btn-link p-0 text-decoration-none fw-bold\">Read More</a>")
                            .append("<span class=\"text-muted small\"><i class=\"bi bi-link-45deg\"></i> ")
                            .append(article.getReferences().size()).append(" Refs</span>")
                            .append("</div></div></div></div>");
                } catch (Exception e) { e.printStackTrace(); }
            }
            html.append("</div>");
        }

        html.append("</div>");

        html.append("<footer class=\"mt-5 py-4 bg-white border-top\">")
                .append("<div class=\"container text-center text-muted\">")
                .append("<small>© 2026 University of Tehran - Internet Engineering Project</small>")
                .append("</div></footer>");

        html.append("</body></html>");

        return html.toString().getBytes();
    }
}
