package tn.esprit.tpcafeghofranhajjej.entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor // par defaut
@AllArgsConstructor //personalisé
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Adresse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    String rue;
    String ville;
    int CodePostal;


}
