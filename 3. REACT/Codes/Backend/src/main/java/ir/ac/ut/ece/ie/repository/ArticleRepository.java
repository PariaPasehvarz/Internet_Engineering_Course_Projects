package ir.ac.ut.ece.ie.repository;

import ir.ac.ut.ece.ie.model.Article;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class ArticleRepository {

    private final Map<String, Article> articles = new ConcurrentHashMap<>();

    public List<Article> findAll() {
        return articles.values().stream()
                .sorted(Comparator.comparingInt((Article a) -> getIncomingReferencesCount(a.getTitle()))
                        .reversed()
                        .thenComparing(Article::getCreatedAt, Comparator.reverseOrder()))
                .collect(Collectors.toList());
    }


    private int getIncomingReferencesCount(String title) {
        return (int) articles.values().stream()
                .filter(article -> article.getReferences() != null &&
                        article.getReferences().contains(title))
                .count();
    }

    public Optional<Article> findByTitle(String title) {
        return Optional.ofNullable(articles.get(title));
    }

    public boolean save(Article article) {
        if (articles.containsKey(article.getTitle())) {
            return false;
        }
        articles.put(article.getTitle(), article);
        return true;
    }

    public List<Article> search(String query) {
        String lowerQuery = query.toLowerCase();

        return articles.values().stream()
                .filter(a -> a.getTitle().toLowerCase().contains(lowerQuery) ||
                        a.getSummary().toLowerCase().contains(lowerQuery))

                .sorted((a, b) -> {
                    boolean aInTitle = a.getTitle().toLowerCase().contains(lowerQuery);
                    boolean bInTitle = b.getTitle().toLowerCase().contains(lowerQuery);

                    if (aInTitle && !bInTitle) return -1;
                    if (!aInTitle && bInTitle) return 1;

                    return a.getCreatedAt().compareTo(b.getCreatedAt());
                })
                .collect(Collectors.toList());
    }
}