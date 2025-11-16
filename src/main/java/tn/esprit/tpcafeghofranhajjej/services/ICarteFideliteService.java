package tn.esprit.tpcafeghofranhajjej.services;

import tn.esprit.tpcafeghofranhajjej.entities.Article;
import tn.esprit.tpcafeghofranhajjej.entities.CarteFidelite;

import java.util.List;

public interface ICarteFideliteService {
     CarteFidelite addCarte(CarteFidelite carte);
    List<CarteFidelite> saveCarte(List<CarteFidelite>   carteFidelites);
    CarteFidelite selectCarteeByIdWithGet(long idCarteFidelite);
    List<CarteFidelite> selectAllCarte();
    void deleteCarte(CarteFidelite carte);
    void deleteCarte();
    void deleteCarteById(long idCarteFidelite);
    long countingCartes();
    boolean verifCarteeById(long idCarteFidelite);
     CarteFidelite selectCarteeByIdWithOrElse(long idCarteFidelite);
}

