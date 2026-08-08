package ir.ac.ut.ece.ie.service;

import ir.ac.ut.ece.ie.dto.ArticleRequest;
import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.model.User;
import ir.ac.ut.ece.ie.repository.ArticleRepository;
import ir.ac.ut.ece.ie.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;

    @Autowired
    public ArticleService(ArticleRepository articleRepository, UserRepository userRepository) {
        this.articleRepository = articleRepository;
        this.userRepository = userRepository;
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

        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();

        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));

        Article newArticle = new Article(
                request.getTitle(),
                request.getSummary(),
                request.getBody()
        );

        newArticle.setUser(currentUser);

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