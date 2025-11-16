package tn.esprit.tpcafeghofranhajjej.DTO;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import tn.esprit.tpcafeghofranhajjej.entities.TypeArticle;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArticleResponse {
    long idArticle;
    String nomArticle;
    float prixArticle;
    @Enumerated(EnumType.ORDINAL)
    TypeArticle typeArticle;
}
