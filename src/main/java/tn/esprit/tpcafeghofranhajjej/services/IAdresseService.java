package tn.esprit.tpcafeghofranhajjej.services;

import tn.esprit.tpcafeghofranhajjej.DTO.AdresseRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseResponse;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
import tn.esprit.tpcafeghofranhajjej.entities.Article;

import java.util.List;

public interface IAdresseService {
    AdresseResponse addAdresse(AdresseRequest a);
    List<AdresseResponse>  saveAdresse(List<AdresseRequest> adressesRequest);
    AdresseResponse selectAdresseByIdWithGet(long id);
    List<AdresseResponse> selectAllAdresses();
    void deleteAdresse(Adresse a);
    void deleteAdresse();
    void deleteAdresseeById(long idAdresse);
    long countingAdresse();
    boolean verifAdresseById(long idAdresse);
    AdresseResponse selectAdresseByIdWithOrElse(long idAdresse);
}


