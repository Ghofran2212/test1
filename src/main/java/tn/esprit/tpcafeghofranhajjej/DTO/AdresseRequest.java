package tn.esprit.tpcafeghofranhajjej.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdresseRequest {
    String rue;
    String ville;
    int CodePostal;

}
