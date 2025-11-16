package tn.esprit.tpcafeghofranhajjej.services;

import tn.esprit.tpcafeghofranhajjej.DTO.ArticleRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.ArticleResponse;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
import tn.esprit.tpcafeghofranhajjej.entities.Article;

import java.util.List;

public interface IArticleService {
    ArticleResponse addArticle(ArticleRequest articleRequest);
    List<ArticleResponse> saveArticle(List<ArticleRequest> articlesRequest);
    ArticleResponse selectArticleByIdWithGet(long idArticle);
    List<ArticleResponse> selectAllArticle();
    void deleteArticle(Article article);
    void deleteArticle();
    void deleteArticleeById(long idArticle);
    long countingAritcle();
    boolean verifArticleById(long idArticle);
    ArticleResponse selectArticleByIdWithOrElse(long idArticle);
}
