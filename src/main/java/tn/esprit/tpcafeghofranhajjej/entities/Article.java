package tn.esprit.tpcafeghofranhajjej.entities;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;


@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor // par defaut
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idArticle;
    String nomArticle;
    float prixArticle;
    @Enumerated(EnumType.ORDINAL)
    TypeArticle typeArticle;
    @OneToMany(mappedBy = "article")
    List<Detail_Commande> detailCommandes;
    @ManyToMany(mappedBy = "articls")
    List<Promotion> promotions;
}
