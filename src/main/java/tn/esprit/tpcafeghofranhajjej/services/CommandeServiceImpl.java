package tn.esprit.tpcafeghofranhajjej.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpcafeghofranhajjej.entities.Commande;
import tn.esprit.tpcafeghofranhajjej.reposotires.CommandeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class CommandeServiceImpl implements ICommandeService {

    private final CommandeRepository commandeRepository;

    @Override
    public Commande addCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    @Override
    public List<Commande> saveCommande(List<Commande> commandes) {
        return commandeRepository.saveAll(commandes);
    }

    @Override
    public Commande selectCommandeByIdWithGet(long idCommande) {
        return commandeRepository.findById(idCommande).get();
    }

    @Override
    public List<Commande> selectAllCommande() {
        return commandeRepository.findAll();
    }

    @Override
    public void deleteCommande(Commande commande) {
        commandeRepository.delete(commande);
    }

    @Override
    public void deleteCommande() {
        commandeRepository.deleteAll();
    }

    @Override
    public void deleteCommandeById(long idCommande) {
        commandeRepository.deleteById(idCommande);
    }

    @Override
    public long countingCommandes() {
        return commandeRepository.count();
    }

    @Override
    public boolean verifCommandeById(long idCommande) {
        return commandeRepository.existsById(idCommande);
    }

    @Override

    public Commande selectCommandeByIdWithOrElse(long idCommande) {
        Commande commandeTest = Commande.builder()
                .idCommande(0)
                .dateCommande(LocalDate.of(2024, 11, 4)) // exemple de date
                .build();

        return commandeRepository.findById(idCommande)
                .orElse(commandeTest);
    }

}
