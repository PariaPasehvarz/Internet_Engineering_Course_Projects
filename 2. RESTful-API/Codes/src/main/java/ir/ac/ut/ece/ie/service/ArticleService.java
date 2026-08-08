package ir.ac.ut.ece.ie.service;

import ir.ac.ut.ece.ie.dto.ArticleRequest;
import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Article getArticleByTitle(String title) {
        return articleRepository.findByTitle(title)
                .orElseThrow(() -> new RuntimeException("Article not found with title: " + title));
    }

    public Article createArticle(ArticleRequest request) {
        if (articleRepository.findByTitle(request.getTitle()).isPresent()) {
            throw new IllegalArgumentException("An article with this title already exists.");
        }

        Article newArticle = new Article(
                request.getTitle(),
                request.getSummary(),
                request.getBody()
        );

        if (request.getReferences() != null && !request.getReferences().isEmpty()) {
            List<String> validReferences = request.getReferences().stream()
                    .filter(refTitle -> articleRepository.findByTitle(refTitle).isPresent())
                    .collect(Collectors.toList());

            newArticle.setReferences(validReferences);
        }

        articleRepository.save(newArticle);
        return newArticle;
    }

    public List<Article> searchArticles(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllArticles();
        }

        return articleRepository.search(query);
    }
}