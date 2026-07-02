package ir.ac.ut.ece.ie.repository;

import ir.ac.ut.ece.ie.model.Article;
import java.util.*;
import java.util.stream.Collectors;

public class ArticleRepository {
    private static final List<Article> articles = Collections.synchronizedList(new ArrayList<>());

    public static synchronized boolean addArticle(Article article) {
        for (Article a : articles) {
            if (a.getTitle().equalsIgnoreCase(article.getTitle())) {
                return false;
            }
        }

        articles.add(article);

        for (String refTitle : article.getReferences()) {
            String normalizedTitle = refTitle.trim();
            for (Article existingArticle : articles) {
                if (existingArticle.getTitle().equalsIgnoreCase(normalizedTitle)) {
                    existingArticle.incrementIncomingReferenceCount();
                    break;
                }
            }
        }

        return true;
    }

    public static List<Article> getAllArticles() {
        return articles.stream()
                .sorted((a1, a2) -> {
                    int ref1 = a1.getIncomingReferenceCount();
                    int ref2 = a2.getIncomingReferenceCount();

                    if (ref1 != ref2) {
                        return Integer.compare(ref2, ref1);
                    }
                    return a2.getCreatedAt().compareTo(a1.getCreatedAt());
                })
                .collect(Collectors.toList());
    }

    public static List<Article> search(String query) {
        String lowerQuery = query.toLowerCase();

        return articles.stream()
                .filter(a -> a.getTitle().toLowerCase().contains(lowerQuery) ||
                        a.getSummary().toLowerCase().contains(lowerQuery))
                .sorted((a1, a2) -> {
                    // Title match priority
                    boolean a1InTitle = a1.getTitle().toLowerCase().contains(lowerQuery);
                    boolean a2InTitle = a2.getTitle().toLowerCase().contains(lowerQuery);

                    if (a1InTitle && !a2InTitle) return -1;
                    if (!a1InTitle && a2InTitle) return 1;

                    int ref1 = a1.getIncomingReferenceCount();
                    int ref2 = a2.getIncomingReferenceCount();

                    if (ref1 != ref2) {
                        return Integer.compare(ref2, ref1);
                    }

                    return a2.getCreatedAt().compareTo(a1.getCreatedAt());
                })
                .collect(Collectors.toList());
    }
}