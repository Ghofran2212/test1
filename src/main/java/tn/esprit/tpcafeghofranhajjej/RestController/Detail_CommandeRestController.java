package tn.esprit.tpcafeghofranhajjej.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpcafeghofranhajjej.entities.Detail_Commande;
import tn.esprit.tpcafeghofranhajjej.services.IDetail;

import java.util.List;
@Tag(name="Detail_Commande")
@AllArgsConstructor
@RestController
@RequestMapping("/detailsCommande")
public class Detail_CommandeRestController {

    private IDetail detailCommandeService;

    @PostMapping
    public Detail_Commande addDetailCommande(@RequestBody Detail_Commande detailCommande) {
        return detailCommandeService.addDetailCommande(detailCommande);
    }

    @GetMapping("selectById/{id}")
    public Detail_Commande findById(@PathVariable long id) {
        return detailCommandeService.selectDetailCommandeByIdWithGet(id);
    }

    @GetMapping("selectByid")
    public Detail_Commande findById2(@RequestParam long idDetailCommande) {
        return detailCommandeService.selectDetailCommandeByIdWithOrElse(idDetailCommande);
    }

    @GetMapping
    public List<Detail_Commande> findAll() {
        return detailCommandeService.selectAllDetailCommandes();
    }

    @DeleteMapping("deleteById/{id}")
    public void deleteDetailById(@PathVariable long id) {
        detailCommandeService.deleteDetailCommandeById(id);
    }

    @DeleteMapping("deleteById")
    public void deleteById2(@RequestParam long idDetailCommande) {
        detailCommandeService.deleteDetailCommandeById(idDetailCommande);
    }

    @DeleteMapping(value = "/ad", consumes = "application/json")
    public void deleteDetail(@RequestBody Detail_Commande detailCommande) {
        detailCommandeService.deleteDetailCommande(detailCommande);
    }

    @PutMapping("count")
    public Long count() {
        return detailCommandeService.countingDetailCommandes();
    }

    @PutMapping("verif/{id}")
    public boolean verif(@PathVariable long id) {
        return detailCommandeService.verifDetailCommandeById(id);
    }

    @PutMapping("saveall")
    public void saveAll(@RequestBody List<Detail_Commande> details) {
        detailCommandeService.selectAllDetailCommandes();
    }
}
