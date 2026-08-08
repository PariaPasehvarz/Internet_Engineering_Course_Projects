package ir.ac.ut.ece.ie.dynamiccontentserver;

import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import java.util.Map;
import java.util.List;

public class AddArticle {

    public byte[] pageBody(Map<String, String> params) {
        if (params.containsKey("title")) {
            return processPostRequest(params);
        }
        return generateFormHtml();
    }

    private byte[] processPostRequest(Map<String, String> params) {
        String title = params.get("title");
        String summary = params.get("summary");
        String bodyText = params.get("body");
        String refs = params.getOrDefault("references", "");

        Article newArticle = new Article(title, summary, bodyText);

        if (!refs.isEmpty()) {
            String[] selectedRefs = refs.split(",");
            for (String r : selectedRefs) {
                newArticle.getReferences().add(r.trim());
            }
        }

        boolean success = ArticleRepository.addArticle(newArticle);

        StringBuilder response = new StringBuilder();
        response.append("<html><head>")
                .append("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">")
                .append("<style>body { background-color: #f8f9fa; }</style>")
                .append("</head><body class=\"d-flex align-items-center\" style=\"height: 100vh;\">")
                .append("<div class=\"container text-center\">")
                .append("<div class=\"row justify-content-center\"><div class=\"col-md-6\">")
                .append("<div class=\"card shadow-lg border-0 p-5 rounded-4\">");

        if (success) {
            response.append("<div class=\"text-success mb-4\"><svg xmlns=\"http://www.w3.org/2000/svg\" width=\"64\" height=\"64\" fill=\"currentColor\" class=\"bi bi-check-circle-fill\" viewBox=\"0 0 16 16\"><path d=\"M16 8A8 8 0 1 1 0 8a8 8 0 0 1 16 0m-3.97-3.03a.75.75 0 0 0-1.08.022L7.477 9.417 5.384 7.323a.75.75 0 0 0-1.06 1.06L6.97 11.03a.75.75 0 0 0 1.079-.02l3.992-4.99a.75.75 0 0 0-.01-1.05z\"/></svg></div>")
                    .append("<h2 class=\"fw-bold mb-3\">Published!</h2>")
                    .append("<p class=\"text-muted mb-4\">Your article has been successfully added to the platform.</p>")
                    .append("<a href=\"Home\" class=\"btn btn-primary btn-lg w-100 rounded-pill\">Go to Feed</a>");
        } else {
            response.append("<div class=\"text-danger mb-4\"><svg xmlns=\"http://www.w3.org/2000/svg\" width=\"64\" height=\"64\" fill=\"currentColor\" class=\"bi bi-exclamation-triangle-fill\" viewBox=\"0 0 16 16\"><path d=\"M8.982 1.566a1.13 1.13 0 0 0-1.96 0L.165 13.233c-.457.778.091 1.767.98 1.767h13.713c.889 0 1.438-.99.98-1.767zM8 5c.535 0 .954.462.9.995l-.35 3.507a.552.552 0 0 1-1.1 0L7.1 5.995A.905.905 0 0 1 8 5m.002 6a1 1 0 1 1 0 2 1 1 0 0 1 0-2\"/></svg></div>")
                    .append("<h2 class=\"fw-bold mb-3\">Submission Failed</h2>")
                    .append("<p class=\"text-muted mb-4\">An article with this title already exists. Please choose a unique title.</p>")
                    .append("<a href=\"AddArticle\" class=\"btn btn-warning btn-lg w-100 rounded-pill\">Try Again</a>");
        }

        response.append("</div></div></div></div></body></html>");
        return response.toString().getBytes();
    }

    private byte[] generateFormHtml() {
        StringBuilder html = new StringBuilder();
        html.append("<html><head>")
                .append("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css\" rel=\"stylesheet\">")
                .append("<style>")
                .append("body { background-color: #f8f9fa; }")
                .append(".form-card { border: none; border-radius: 20px; }")
                .append(".header-gradient { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 30px; border-radius: 20px 20px 0 0; }")
                .append("</style>")
                .append("<title>New Article</title></head><body>")

                .append("<div class=\"container mt-5 mb-5\">")
                .append("<div class=\"row justify-content-center\">")
                .append("<div class=\"col-lg-8\">")
                .append("<div class=\"card shadow-lg form-card\">")

                .append("<div class=\"header-gradient text-center\">")
                .append("<h2 class=\"mb-0 fw-bold\">Create New Article</h2>")
                .append("<p class=\"mb-0 opacity-75\">Share your research with the world</p>")
                .append("</div>")

                .append("<div class=\"card-body p-4\">")
                .append("<form action=\"AddArticle\" method=\"POST\">")

                .append("<div class=\"mb-4\">")
                .append("<label class=\"form-label fw-bold\">Article Title</label>")
                .append("<input type=\"text\" name=\"title\" class=\"form-control form-control-lg\" placeholder=\"Enter a unique title...\" required></div>")

                .append("<div class=\"mb-4\">")
                .append("<label class=\"form-label fw-bold\">Summary (Abstract)</label>")
                .append("<textarea name=\"summary\" class=\"form-control\" rows=\"3\" placeholder=\"A brief overview...\" required></textarea></div>")

                .append("<div class=\"mb-4\">")
                .append("<label class=\"form-label fw-bold\">Main Content</label>")
                .append("<textarea name=\"body\" class=\"form-control\" rows=\"8\" placeholder=\"Write your content here...\" required></textarea></div>");

        List<Article> existingArticles = ArticleRepository.getAllArticles();
        if (!existingArticles.isEmpty()) {
            html.append("<div class=\"mb-4 shadow-sm p-3 rounded bg-light border\">")
                    .append("<label class=\"form-label fw-bold text-primary\">Link References:</label>")
                    .append("<div style=\"max-height: 180px; overflow-y: auto;\">");

            for (Article a : existingArticles) {
                html.append("<div class=\"form-check mb-2\">")
                        .append("<input class=\"form-check-input\" type=\"checkbox\" name=\"references\" value=\"")
                        .append(a.getTitle()).append("\" id=\"ref-").append(a.hashCode()).append("\">")
                        .append("<label class=\"form-check-label\" for=\"ref-").append(a.hashCode()).append("\">")
                        .append(a.getTitle())
                        .append("</label></div>");
            }
            html.append("</div></div>");
        }

        html.append("<div class=\"d-grid gap-2\">")
                .append("<button type=\"submit\" class=\"btn btn-primary btn-lg rounded-pill\">Publish Article</button>")
                .append("<a href=\"Home\" class=\"btn btn-link text-muted text-decoration-none\">Cancel and return</a>")
                .append("</div>")
                .append("</form></div></div></div></div></div></body></html>");

        return html.toString().getBytes();
    }
}