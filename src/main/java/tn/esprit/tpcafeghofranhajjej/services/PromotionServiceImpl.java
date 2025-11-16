package tn.esprit.tpcafeghofranhajjej.services;

import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;
import tn.esprit.tpcafeghofranhajjej.entities.Promotion;
import tn.esprit.tpcafeghofranhajjej.reposotires.PromotionRepository;

import java.time.LocalDate;
import java.util.List;
@Service
@AllArgsConstructor
@Builder

public class PromotionServiceImpl implements IPromotionService {
    private PromotionRepository promotionRepository;

    @Override
    public Promotion addPromotion(Promotion promotion) {
        Promotion promotion1 = promotionRepository.save(promotion);
        return promotion1;

    }

    @Override
    public List<Promotion> savePromotion(List<Promotion> promotions) {
        List<Promotion> ListPromotion = promotionRepository.saveAll(promotions);
        return ListPromotion;


    }

    @Override
    public Promotion selectPromotionByIdWithGet(long idPromotion) {
        Promotion promotion = promotionRepository.findById(idPromotion).get();
        return promotion;

    }

    @Override
    public List<Promotion> selectAllPromotion() {
        List<Promotion> promotions = promotionRepository.findAll();
        return promotions;


    }

    @Override
    public void deletePromotion(Promotion promotion) {
        promotionRepository.delete(promotion);


    }

    @Override
    public void deletePromotionById(long idPromotion) {
        promotionRepository.deleteById(idPromotion);

    }

    @Override
    public long countingPromotion() {
        return    promotionRepository.count();

    }

    @Override
    public boolean verifPromotionById(long idPromotion) {
        return   promotionRepository.existsById(idPromotion);

    }


    @Override
    public Promotion selectPromotionByIdWithOrElse(long idPromotion) {
        Promotion promotionTest = Promotion.builder()
                .idPromotion(0)
                .dateDebutPromo(LocalDate.of(2024, 11, 4)) // exemple de date
                .dateFinPromo(LocalDate.of(2024, 12, 4))
                .build(); // ← très important

        return promotionRepository.findById(idPromotion)
                .orElse(promotionTest);
    }
    }

