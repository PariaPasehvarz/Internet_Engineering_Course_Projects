package ir.ac.ut.ece.ie.dynamiccontentserver;

import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;

public class ArticleDetail {

    public byte[] pageBody(Map<String, String> params) {
        String targetTitle = params.getOrDefault("title", "").trim();

        Optional<Article> articleOpt = ArticleRepository.getAllArticles().stream()
                .filter(a -> a.getTitle().equalsIgnoreCase(targetTitle))
                .findFirst();

        StringBuilder html = new StringBuilder();
        html.append("<html><head>")
                .append("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">")
                .append("<style>")
                .append("body { background-color: #f4f7f6; color: #2d3436; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }")
                .append(".article-container { max-width: 900px; margin-top: 50px; margin-bottom: 50px; border-radius: 20px; border: none; }")
                .append(".abstract-box { background-color: #f1f3f9; border-left: 5px solid #667eea; padding: 25px; border-radius: 0 15px 15px 0; font-style: italic; }")
                .append(".content-body { font-size: 1.15rem; line-height: 1.9; text-align: justify; color: #444; }")
                .append(".ref-link { transition: all 0.2s; border-radius: 8px; margin-bottom: 5px; }")
                .append(".ref-link:hover { background-color: #eef2ff; padding-left: 15px; }")
                .append(".meta-info { font-size: 0.9rem; color: #636e72; }")
                .append("</style>")
                .append("<title>Article Detail</title></head><body>");

        html.append("<nav class=\"navbar navbar-light bg-white shadow-sm mb-4\">")
                .append("<div class=\"container\">")
                .append("<a class=\"navbar-brand fw-bold\" href=\"Home\" style=\"color: #667eea;\">Back to Hub</a>")
                .append("</div></nav>");

        html.append("<div class=\"container shadow-sm bg-white p-5 article-container\">");

        if (articleOpt.isPresent()) {
            Article article = articleOpt.get();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy - HH:mm");
            String formattedDate = article.getCreatedAt().format(formatter);

            html.append("<h1 class=\"display-5 fw-bold mb-3\" style=\"color: #2d3436;\">").append(article.getTitle()).append("</h1>")
                    .append("<div class=\"d-flex align-items-center mb-4 meta-info\">")
                    .append("<span class=\"me-3\">").append(formattedDate).append("</span>")
                    .append("<span>Scientific Report</span>")
                    .append("</div>")
                    .append("<hr class=\"mb-5\">")

                    .append("<div class=\"abstract-box mb-5 shadow-sm\">")
                    .append("<h5 class=\"fw-bold text-uppercase\" style=\"font-size: 0.85rem; letter-spacing: 1px; color: #667eea;\">Abstract</h5>")
                    .append("<p class=\"mb-0\">").append(article.getSummary()).append("</p>")
                    .append("</div>")

                    .append("<div class=\"content-body mb-5\">")
                    .append(article.getBody().replace("\n", "<br>"))
                    .append("</div>");

            if (article.getReferences() != null && !article.getReferences().isEmpty()) {
                html.append("<div class=\"mt-5 pt-4 border-top\">")
                        .append("<h4 class=\"fw-bold mb-4\">References</h4>")
                        .append("<div class=\"list-group list-group-flush\">");

                for (String refTitle : article.getReferences()) {
                    try {
                        String encodedRef = URLEncoder.encode(refTitle, StandardCharsets.UTF_8.name());
                        html.append("<a href=\"ArticleDetail?title=").append(encodedRef)
                                .append("\" class=\"list-group-item list-group-item-action border-0 ref-link text-primary\">")
                                .append(refTitle)
                                .append("</a>");
                    } catch (Exception e) {
                        html.append("<div class=\"list-group-item\">").append(refTitle).append("</div>");
                    }
                }
                html.append("</div></div>");
            }

        } else {
            html.append("<div class=\"text-center py-5\">")
                    .append("<h2 class=\"text-danger\">404 - Article Not Found</h2>")
                    .append("<p class=\"text-muted\">The requested article could not be located in our repository.</p>")
                    .append("<a href=\"Home\" class=\"btn btn-primary rounded-pill px-4 mt-3\">Return Home</a>")
                    .append("</div>");
        }

        html.append("</div>");

        html.append("<div class=\"text-center pb-5 text-muted small\">")
                .append("End of document. Read on <strong>ArticleHub</strong>")
                .append("</div>")
                .append("</body></html>");

        return html.toString().getBytes();
    }
}