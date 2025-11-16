package tn.esprit.tpcafeghofranhajjej.entities;
import jakarta.persistence.*;

import java.time.LocalDate;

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

public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idClien;
    String nom;
    String prenom;
    LocalDate dateNaissance;
    @OneToOne
    Adresse adresse;
    @OneToOne
    CarteFidelite cartefild;
    @OneToMany(mappedBy = "cl")
    List<Commande> commandes;
}
