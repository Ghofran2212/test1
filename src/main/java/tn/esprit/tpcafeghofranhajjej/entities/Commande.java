package tn.esprit.tpcafeghofranhajjej.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idCommande;

    LocalDate dateCommande;

    float totalCommande;

    @Enumerated(EnumType.ORDINAL)
    StatusCommande statusCommande;
    @ManyToOne
    Client cl;
@OneToMany(mappedBy = "commande")
    List<Detail_Commande> detailCommandes;
}
