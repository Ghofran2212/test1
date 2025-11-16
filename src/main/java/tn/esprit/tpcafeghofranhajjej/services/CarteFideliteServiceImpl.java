package tn.esprit.tpcafeghofranhajjej.services;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
import tn.esprit.tpcafeghofranhajjej.entities.Article;
import tn.esprit.tpcafeghofranhajjej.entities.CarteFidelite;
import tn.esprit.tpcafeghofranhajjej.reposotires.CarteFideliteRepository;

import java.util.List;
@AllArgsConstructor
@Builder
@Service

public class CarteFideliteServiceImpl implements ICarteFideliteService{
    private CarteFideliteRepository carteFideliteRepository;
    @Override
    public CarteFidelite addCarte(CarteFidelite carte) {
        CarteFidelite cartes =carteFideliteRepository.save(carte);
        return cartes;
        }


    @Override
    public List<CarteFidelite> saveCarte(List<CarteFidelite> carteFidelites) {
        List<CarteFidelite> carteFidelites1= carteFideliteRepository.saveAll(carteFidelites);
        return  carteFidelites1;
    }

    @Override
    public CarteFidelite selectCarteeByIdWithGet(long idCarteFidelite) {
        CarteFidelite carteFidelite = carteFideliteRepository.findById(idCarteFidelite).get();
        return carteFidelite;

    }

    @Override
    public List<CarteFidelite> selectAllCarte() {
        List<CarteFidelite> carteFidelites=carteFideliteRepository.findAll();
        return carteFidelites;

    }

    @Override
    public void deleteCarte(CarteFidelite carte) {
        carteFideliteRepository.delete(carte);

    }

    @Override
    public void deleteCarte() {
        carteFideliteRepository.deleteAll();

    }

    @Override
    public void deleteCarteById(long idCarteFidelite) {
        carteFideliteRepository.deleteById(idCarteFidelite);

    }

    @Override
    public long countingCartes() {
        return carteFideliteRepository.count();
    }

    @Override
    public boolean verifCarteeById(long idCarteFidelite) {
        return carteFideliteRepository.existsById(idCarteFidelite);
    }

    @Override
    public CarteFidelite selectCarteeByIdWithOrElse(long idCarteFidelite) {
        CarteFidelite carteTest =
                CarteFidelite.builder().idCarteFidelite(0).pointAccumules(0).build();
        CarteFidelite carteFidelites = carteFideliteRepository.findById(idCarteFidelite).orElse(carteTest);
        return carteFidelites;
    }


}
