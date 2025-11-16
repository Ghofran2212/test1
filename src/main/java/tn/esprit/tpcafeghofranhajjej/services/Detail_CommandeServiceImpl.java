package tn.esprit.tpcafeghofranhajjej.services;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;
import tn.esprit.tpcafeghofranhajjej.entities.Detail_Commande;
import tn.esprit.tpcafeghofranhajjej.reposotires.Detail_CommandeRepository;

import java.util.List;

@Service
@AllArgsConstructor
@Builder
public class Detail_CommandeServiceImpl implements IDetail {

    private  Detail_CommandeRepository detailCommandeRepository;

    @Override
    public Detail_Commande addDetailCommande(Detail_Commande detailCommande) {
        return detailCommandeRepository.save(detailCommande);
    }

    @Override
    public List<Detail_Commande> saveDetailCommande(List<Detail_Commande> detailCommandes) {
        return detailCommandeRepository.saveAll(detailCommandes);
    }

    @Override
    public Detail_Commande selectDetailCommandeByIdWithGet(long id) {
        return detailCommandeRepository.findById(id).get();
    }

    @Override
    public List<Detail_Commande> selectAllDetailCommandes() {
        return detailCommandeRepository.findAll();
    }

    @Override
    public void deleteDetailCommande(Detail_Commande detailCommande) {
        detailCommandeRepository.delete(detailCommande);
    }

    @Override
    public void deleteDetailCommandes() {
        detailCommandeRepository.deleteAll();
    }

    @Override
    public void deleteDetailCommandeById(long id) {
        detailCommandeRepository.deleteById(id);
    }

    @Override
    public long countingDetailCommandes() {
        return detailCommandeRepository.count();
    }

    @Override
    public boolean verifDetailCommandeById(long id) {
        return detailCommandeRepository.existsById(id);
    }

    @Override
    public Detail_Commande selectDetailCommandeByIdWithOrElse(long id) {
        Detail_Commande detailCommandeTest = Detail_Commande.builder()
                .idDetail(0).quantite(0)
                .build();

        return detailCommandeRepository.findById(id)
                .orElse(detailCommandeTest);
    }
}
