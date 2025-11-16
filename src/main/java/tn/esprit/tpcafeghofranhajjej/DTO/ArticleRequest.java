package tn.esprit.tpcafeghofranhajjej.DTO;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import tn.esprit.tpcafeghofranhajjej.entities.TypeArticle;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleRequest {
    String nomArticle;
    float prixArticle;
    @Enumerated(EnumType.ORDINAL)
    TypeArticle typeArticle;
}
