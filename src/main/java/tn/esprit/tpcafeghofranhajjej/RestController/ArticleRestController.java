package tn.esprit.tpcafeghofranhajjej.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpcafeghofranhajjej.entities.Article;
import tn.esprit.tpcafeghofranhajjej.services.IArticleService;

import java.util.List;
@Tag(name = "Article")
@AllArgsConstructor
@RestController
@RequestMapping("/articles")

public class ArticleRestController {
    private IArticleService articleService;


    @PostMapping
    public Article addArticle(@RequestBody Article article) {
        return articleService.addArticle(article);
    }

    @GetMapping("selectById/{id}")
    public Article findById(@PathVariable long id) {
        return articleService.selectArticleByIdWithGet(id);
    }

    @GetMapping("selectByid")
    public Article findById2(@RequestParam long idArticle) {
        return articleService.selectArticleByIdWithOrElse(idArticle);
    }

    @GetMapping
    public List<Article> findAll() {
        return articleService.selectAllArticle();
    }

    @DeleteMapping("deleteById/{id}")
    public void deleteArticleById(@PathVariable long id) {
        articleService.deleteArticleeById(id);
    }

    @DeleteMapping("deleteById")
    public void deleteById2(@RequestParam long idArticle) {
        articleService.deleteArticleeById(idArticle);
    }

    @DeleteMapping(value = "/ad", consumes = "application/json")
    public void deleteArticle(@RequestBody Article article) {
        articleService.deleteArticle(article);
    }

    @PutMapping("count")
    public Long count() {
        return articleService.countingAritcle();
    }

    @PutMapping("verif/{id}")
    public boolean verif(@PathVariable long id) {
        return articleService.verifArticleById(id);
    }
    @PutMapping("saveall")
    public void saveAll(@RequestBody List<Article> articles) {
        articleService.selectAllArticle();
    }

}
