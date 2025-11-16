package tn.esprit.tpcafeghofranhajjej.DTO;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AdresseResponse {
    long id;
    String rue;
    String ville;
    int CodePostal;
}
