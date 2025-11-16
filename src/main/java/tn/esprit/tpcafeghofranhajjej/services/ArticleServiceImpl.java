package tn.esprit.tpcafeghofranhajjej.services;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseResponse;
import tn.esprit.tpcafeghofranhajjej.DTO.ArticleRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.ArticleResponse;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
import tn.esprit.tpcafeghofranhajjej.entities.Article;
import tn.esprit.tpcafeghofranhajjej.mappers.IArticlemappers;
import tn.esprit.tpcafeghofranhajjej.reposotires.ArticleRepository;

import java.util.ArrayList;
import java.util.List;
@AllArgsConstructor
@Service
@Builder
public class ArticleServiceImpl implements IArticleService{
private ArticleRepository articleRepository;
private IArticlemappers articlemappers;
    @Override
    public ArticleResponse addArticle(ArticleRequest articleRequest) {
        Article article = articlemappers.toEntity(articleRequest);
        Article article1=articleRepository.save(article);
        return articlemappers.toDto(article1);
    }
    @Override
    public List<ArticleResponse> saveArticle(List<ArticleRequest> articlesRequest) {
        List<Article> resultat = new ArrayList<>();
        for (ArticleRequest a : articlesRequest) {
            resultat.add(articlemappers.toEntity(a));
        }
        List<Article> resultatRepo = articleRepository.saveAll(resultat);
        List<ArticleResponse> articleResponsees = new ArrayList<>();
        for (Article article : resultatRepo) {
            articleResponsees.add((articlemappers.toDto(article)
            ));
        }
        return  articleResponsees;
    }

    @Override
    public ArticleResponse selectArticleByIdWithGet(long idArticle) {
        return articlemappers.toDto(articleRepository.findById(idArticle).get());

    }

    @Override
    public List<ArticleResponse> selectAllArticle() {
        List<Article> article = articleRepository.findAll();
        List<AdresseResponse> adresseResponses = new ArrayList<>();

        for (Article articles : article) {
            AdresseResponse adresseResponse = articlemappers.toDTO(art)icl;
            adresseResponses.add(adresseResponse);
        }

        return adresseResponses;
    }

    @Override
    public void deleteArticle(Article article) {
        articleRepository.delete(article);


    }

    @Override
    public void deleteArticle() {
        articleRepository.deleteAll();

    }

    @Override
    public void deleteArticleeById(long idArticle) {
        articleRepository.deleteById(idArticle);


    }

    @Override
    public long countingAritcle() {
        return articleRepository.count();
    }

    @Override
    public boolean verifArticleById(long idArticle) {
        return articleRepository.existsById(idArticle);
    }

    @Override
    public ArticleResponse selectArticleByIdWithOrElse(long idArticle) {
        Article articletests =
                Article.builder().idArticle(0).nomArticle("directe").build();
        Article article = articleRepository.findById(idArticle).orElse(articletests);
        return article;

    }


}
