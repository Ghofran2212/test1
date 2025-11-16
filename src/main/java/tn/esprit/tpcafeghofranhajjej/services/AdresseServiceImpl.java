package tn.esprit.tpcafeghofranhajjej.services;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseResponse;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
import tn.esprit.tpcafeghofranhajjej.entities.Article;
import tn.esprit.tpcafeghofranhajjej.mappers.IAdressemappers;
import tn.esprit.tpcafeghofranhajjej.reposotires.AdresseRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Builder
public class AdresseServiceImpl implements IAdresseService {
    private  AdresseRepository adresseRepository;
    private  IAdressemappers adressemappers;

    @Override
    public AdresseResponse addAdresse(AdresseRequest a) {
        Adresse adresse = adressemappers.toEntity(a);
        Adresse adresse1 = adresseRepository.save(adresse);
        return adressemappers.toDTO(adresse1);
    }

    @Override
    public List<AdresseResponse> saveAdresse(List<AdresseRequest> adresseRequests) {

        List<Adresse> resultat = new ArrayList<>();
        for (AdresseRequest a : adresseRequests) {
            resultat.add(adressemappers.toEntity(a));
        }
        List<Adresse> resultatRepo = adresseRepository.saveAll(resultat);
        List<AdresseResponse> resultatFinal = new ArrayList<>();
        for (Adresse ad : resultatRepo) {
           resultatFinal.add((adressemappers.toDTO(ad)
            ));
        }
        return  resultatFinal;
    }

    @Override
    public AdresseResponse selectAdresseByIdWithGet(long id) {
        return adressemappers.toDTO(adresseRepository.findById(id).get());
    }

    @Override
    public List<AdresseResponse> selectAllAdresses() {
        List<Adresse> adresses = adresseRepository.findAll();
        List<AdresseResponse> adresseResponses = new ArrayList<>();

        for (Adresse adresse : adresses) {
            AdresseResponse adresseResponse = adressemappers.toDTO(adresse);
            adresseResponses.add(adresseResponse);
        }

        return adresseResponses;
    }

    @Override
    public void deleteAdresse(Adresse a) {
        adresseRepository.delete(a);
    }

    @Override
    public void deleteAdresse() {
        adresseRepository.deleteAll();

    }

    @Override
    public void deleteAdresseeById(long idAdresse) {
        adresseRepository.deleteById(idAdresse);

    }

    @Override
    public long countingAdresse() {
     return    adresseRepository.count();
    }

    @Override
    public boolean verifAdresseById(long idAdresse) {
       return adresseRepository.existsById(idAdresse);
    }

    @Override
    public AdresseResponse selectAdresseByIdWithOrElse(long idAdresse) {
        Adresse adressetests =
                Adresse.builder().id(0).rue("monjislim").build();
        return adressemappers.toDTO(adresseRepository.findById(idAdresse).orElse(adressetests));



    }
}