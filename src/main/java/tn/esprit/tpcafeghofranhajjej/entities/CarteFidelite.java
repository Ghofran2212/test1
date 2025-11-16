package tn.esprit.tpcafeghofranhajjej.entities;
import jakarta.persistence.*;

import java.time.LocalDate;

import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor // par defaut
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class CarteFidelite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idCarteFidelite;
    int pointAccumules;
    LocalDate dateCreation;
    @OneToOne(mappedBy = "cartefild")
    Client client;

}
