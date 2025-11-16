package tn.esprit.tpcafeghofranhajjej.mappers;

import org.mapstruct.Mapper;
import org.springframework.context.annotation.Primary;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseResponse;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
@Primary
@Mapper(componentModel = "spring")
public interface IAdressemappers {
    Adresse toEntity(AdresseRequest adresseRequest);
    AdresseResponse toDTO(Adresse adresse);
}