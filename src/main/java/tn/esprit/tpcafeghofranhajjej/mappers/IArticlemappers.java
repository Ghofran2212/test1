package tn.esprit.tpcafeghofranhajjej.mappers;

import org.mapstruct.Mapper;
import org.springframework.context.annotation.Primary;
import tn.esprit.tpcafeghofranhajjej.DTO.ArticleRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.ArticleResponse;
import tn.esprit.tpcafeghofranhajjej.entities.Article;

@Primary
@Mapper(componentModel = "spring")
public interface IArticlemappers {
    Article toEntity(ArticleRequest articleRequest);
    ArticleResponse toDto(Article article);
}
