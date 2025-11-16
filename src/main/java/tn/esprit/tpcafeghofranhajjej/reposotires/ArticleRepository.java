package tn.esprit.tpcafeghofranhajjej.reposotires;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpcafeghofranhajjej.entities.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}
