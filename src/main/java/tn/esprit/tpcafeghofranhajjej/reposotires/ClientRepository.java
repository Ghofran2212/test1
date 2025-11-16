package tn.esprit.tpcafeghofranhajjej.reposotires;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpcafeghofranhajjej.entities.Client;

public interface ClientRepository extends JpaRepository<Client,Long> {
}
