package tn.esprit.tpcafeghofranhajjej.entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Detail_Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idDetail;

    String produit;
    int quantite;
    float prix;
    @ManyToOne
    Commande commande;
    @ManyToOne
    Article article;
}
