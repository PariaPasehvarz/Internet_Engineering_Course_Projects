package ir.ac.ut.ece.ie.controller;

import ir.ac.ut.ece.ie.dto.ArticleRequest;
import ir.ac.ut.ece.ie.model.Article;
import ir.ac.ut.ece.ie.service.ArticleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RequestMapping("/articles")

public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping
    public ResponseEntity<List<Article>> getAllArticles() {
        return ResponseEntity.ok(articleService.getAllArticles());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Article>> searchArticles(@RequestParam(value = "q", required = false) String query) {
        return ResponseEntity.ok(articleService.searchArticles(query));
    }

    @GetMapping("/{title}")
    public ResponseEntity<Article> getArticleByTitle(@PathVariable String title) {
        return ResponseEntity.ok(articleService.getArticleByTitle(title));
    }

    @PostMapping
    public ResponseEntity<Article> createArticle(@RequestBody ArticleRequest request) {
        Article createdArticle = articleService.createArticle(request);
        return new ResponseEntity<>(createdArticle, HttpStatus.CREATED);
    }
}