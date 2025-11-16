package tn.esprit.tpcafeghofranhajjej.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpcafeghofranhajjej.entities.CarteFidelite;
import tn.esprit.tpcafeghofranhajjej.services.ICarteFideliteService;

import java.util.List;
@Tag(name="Carte_Fidelite")
@AllArgsConstructor
@RestController
@RequestMapping("/cartesFidelite")
public class CarteFideliteRestController {

    private ICarteFideliteService carteFideliteService;

    @PostMapping
    public CarteFidelite addCarteFidelite(@RequestBody CarteFidelite carteFidelite) {
        return carteFideliteService.addCarte(carteFidelite);
    }

    @GetMapping("selectById/{id}")
    public CarteFidelite findById(@PathVariable long id) {
        return carteFideliteService.selectCarteeByIdWithGet(id);
    }

    @GetMapping("selectByid")
    public CarteFidelite findById2(@RequestParam long idCarte) {
        return carteFideliteService.selectCarteeByIdWithOrElse(idCarte);
    }

    @GetMapping
    public List<CarteFidelite> findAll() {
        return carteFideliteService.selectAllCarte();
    }

    @DeleteMapping("deleteById/{id}")
    public void deleteCarteById(@PathVariable long id) {
        carteFideliteService.deleteCarteById(id);
    }

    @DeleteMapping("deleteById")
    public void deleteById2(@RequestParam long idCarte) {
        carteFideliteService.deleteCarteById(idCarte);
    }

    @DeleteMapping(value = "/ad", consumes = "application/json")
    public void deleteCarte(@RequestBody CarteFidelite carteFidelite) {
        carteFideliteService.deleteCarte(carteFidelite);
    }

    @PutMapping("count")
    public Long count() {
        return carteFideliteService.countingCartes();
    }

    @PutMapping("verif/{id}")
    public boolean verif(@PathVariable long id) {
        return carteFideliteService.verifCarteeById(id);
    }

    @PutMapping("saveall")
    public void saveAll(@RequestBody List<CarteFidelite> cartes) {
        carteFideliteService.saveCarte(cartes);
    }
}
