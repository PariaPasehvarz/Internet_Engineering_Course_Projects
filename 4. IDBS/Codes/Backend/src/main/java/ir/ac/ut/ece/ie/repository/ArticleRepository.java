package ir.ac.ut.ece.ie.repository;

import ir.ac.ut.ece.ie.model.Article;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticleRepository extends ListCrudRepository<Article, Long> {

    Optional<Article> findByTitle(String title);

    @Query("SELECT a FROM Article a " +
            "LEFT JOIN a.citedBy cb " +
            "GROUP BY a.id " +
            "ORDER BY COUNT(cb) DESC, a.createdAt DESC")
    List<Article> findAllOrderedByReferencesAndDate();

    @Query("SELECT a FROM Article a " +
            "WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :query, '%')) " +
            "OR LOWER(a.summary) LIKE LOWER(CONCAT('%', :query, '%')) " +
            "ORDER BY CASE WHEN LOWER(a.title) LIKE LOWER(CONCAT('%', :query, '%')) THEN 0 ELSE 1 END ASC, " +
            "a.createdAt ASC")
    List<Article> searchOrdered(@Param("query") String query);
}