
package tn.esprit.tpcafeghofranhajjej.services;

import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
import tn.esprit.tpcafeghofranhajjej.entities.Commande;

import java.util.List;

public interface ICommandeService {
    Commande addCommande(Commande commande);
    List<Commande> saveCommande(List<Commande> commandes);
    Commande selectCommandeByIdWithGet(long idCommande);
    List<Commande> selectAllCommande();
    void deleteCommande(Commande commande);
    void deleteCommande();
    void deleteCommandeById(long idCommande);
    long countingCommandes();
    boolean verifCommandeById(long idCommande);
    Commande selectCommandeByIdWithOrElse(long idCommande);
}

