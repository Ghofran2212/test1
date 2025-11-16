package tn.esprit.tpcafeghofranhajjej.services;
import tn.esprit.tpcafeghofranhajjej.entities.Detail_Commande;
import java.util.List;

public interface IDetail {
    Detail_Commande addDetailCommande(Detail_Commande detailCommande);
    List<Detail_Commande> saveDetailCommande(List<Detail_Commande> detailCommandes);
    Detail_Commande selectDetailCommandeByIdWithGet(long id);
    List<Detail_Commande> selectAllDetailCommandes();
    void deleteDetailCommande(Detail_Commande detailCommande);
    void deleteDetailCommandes();
    void deleteDetailCommandeById(long id);
    long countingDetailCommandes();
    boolean verifDetailCommandeById(long id);
    Detail_Commande selectDetailCommandeByIdWithOrElse(long id);
}
