package ir.ac.ut.ece.ie.service;

import ir.ac.ut.ece.ie.dto.ArticleRequest;
import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    @Autowired
    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @Transactional(readOnly = true)
    public List<Article> getAllArticles() {
        List<Article> articles = articleRepository.findAllOrderedByReferencesAndDate();
        articles.forEach(a -> a.getReferences().size());
        return articles;
    }

    @Transactional(readOnly = true)
    public Article getArticleByTitle(String title) {
        Article article = articleRepository.findByTitle(title)
                .orElseThrow(() -> new RuntimeException("Article not found: " + title));
        article.getReferences().size();
        return article;
    }

    @Transactional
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
            List<Article> resolvedRefs = request.getReferences().stream()
                    .map(refTitle -> articleRepository.findByTitle(refTitle))
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .collect(Collectors.toList());

            newArticle.setReferences(resolvedRefs);
        }

        return articleRepository.save(newArticle);
    }

    public List<Article> searchArticles(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllArticles();
        }
        return articleRepository.searchOrdered(query);
    }
}