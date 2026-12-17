package spring.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.jpa.model.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long>{

}
