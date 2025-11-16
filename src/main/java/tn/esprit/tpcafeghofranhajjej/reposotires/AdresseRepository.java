package tn.esprit.tpcafeghofranhajjej.reposotires;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;

import java.util.List;

public interface AdresseRepository extends JpaRepository<Adresse,Long> {
    List <Adresse> findByRue(String taher);
    List<Adresse> findByRueAndRue(String no,String po);
    boolean existsByRue(String MM );
    void deleteByRue(String MO);
    long countByRue()


}
