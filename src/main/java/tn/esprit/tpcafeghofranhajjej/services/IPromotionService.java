package tn.esprit.tpcafeghofranhajjej.services;

import tn.esprit.tpcafeghofranhajjej.entities.Promotion;

import java.util.List;

public interface IPromotionService {
    Promotion addPromotion(Promotion promotion);
    List<Promotion> savePromotion(List<Promotion> promotions);
    Promotion selectPromotionByIdWithGet(long idPromotion);
    List<Promotion> selectAllPromotion();
    void deletePromotion(Promotion promotion);
    void deletePromotionById(long idPromotion);
    long countingPromotion();
    boolean verifPromotionById(long idPromotion);
    Promotion selectPromotionByIdWithOrElse(long idPromotion);
}
