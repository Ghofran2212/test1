package tn.esprit.tpcafeghofranhajjej.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpcafeghofranhajjej.entities.Commande;
import tn.esprit.tpcafeghofranhajjej.services.ICommandeService;

import java.util.List;
@Tag(name="Commande")
@AllArgsConstructor
@RestController
@RequestMapping("/commandes")
public class CommandeRestController {

    private ICommandeService commandeService;

    @PostMapping
    public Commande addCommande(@RequestBody Commande commande) {
        return commandeService.addCommande(commande);
    }

    @GetMapping("selectById/{id}")
    public Commande findById(@PathVariable long id) {
        return commandeService.selectCommandeByIdWithGet(id);
    }

    @GetMapping("selectByid")
    public Commande findById2(@RequestParam long idCommande) {
        return commandeService.selectCommandeByIdWithOrElse(idCommande);
    }

    @GetMapping
    public List<Commande> findAll() {
        return commandeService.selectAllCommande();
    }
    @DeleteMapping("deleteById/{id}")
    public void deleteCommandeById(@PathVariable long id) {
        commandeService.deleteCommandeById(id);
    }

    @DeleteMapping("deleteById")
    public void deleteById2(@RequestParam long idCommande) {
        commandeService.deleteCommandeById(idCommande);
    }

    // ❌ Supprimer une commande via l’objet JSON
    @DeleteMapping(value = "/ad", consumes = "application/json")
    public void deleteCommande(@RequestBody Commande commande) {
        commandeService.deleteCommande(commande);
    }

    @PutMapping("count")
    public Long count() {
        return commandeService.countingCommandes();
    }

    @PutMapping("verif/{id}")
    public boolean verif(@PathVariable long id) {
        return commandeService.verifCommandeById(id);
    }

    @PutMapping("saveall")
    public void saveAll(@RequestBody List<Commande> commandes) {
        commandeService.saveCommande(commandes);
    }
}
