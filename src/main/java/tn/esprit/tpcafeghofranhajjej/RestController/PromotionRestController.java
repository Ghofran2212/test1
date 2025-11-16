package tn.esprit.tpcafeghofranhajjej.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpcafeghofranhajjej.entities.Promotion;
import tn.esprit.tpcafeghofranhajjej.services.IPromotionService;

import java.util.List;
@Tag(name="Promotion")
@AllArgsConstructor
@RestController
@RequestMapping("/promotions")
public class PromotionRestController {

    private IPromotionService promotionService;

    @PostMapping
    public Promotion addPromotion(@RequestBody Promotion promotion) {
        return promotionService.addPromotion(promotion);
    }

    @GetMapping("selectById/{id}")
    public Promotion findById(@PathVariable long id) {
        return promotionService.selectPromotionByIdWithGet(id);
    }

    @GetMapping("selectByid")
    public Promotion findById2(@RequestParam long idPromotion) {
        return promotionService.selectPromotionByIdWithOrElse(idPromotion);
    }

    @GetMapping
    public List<Promotion> findAll() {
        return promotionService.selectAllPromotion();
    }

    @DeleteMapping("deleteById/{id}")
    public void deletePromotionById(@PathVariable long id) {
        promotionService.deletePromotionById(id);
    }

    @DeleteMapping("deleteById")
    public void deleteById2(@RequestParam long idPromotion) {
        promotionService.deletePromotionById(idPromotion);
    }

    @DeleteMapping(value = "/ad", consumes = "application/json")
    public void deletePromotion(@RequestBody Promotion promotion) {
        promotionService.deletePromotion(promotion);
    }

    @PutMapping("count")
    public Long count() {
        return promotionService.countingPromotion();
    }

    @PutMapping("verif/{id}")
    public boolean verif(@PathVariable long id) {
        return promotionService.verifPromotionById(id);
    }

    @PutMapping("saveall")
    public void saveAll(@RequestBody List<Promotion> promotions) {
        promotionService.selectAllPromotion();
    }
}
