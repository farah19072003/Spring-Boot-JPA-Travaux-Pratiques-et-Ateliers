package spring.jpa.repository;

import org.springframework.data.domain.Page; 
import org.springframework.data.domain.Pageable; 

import org.springframework.data.jpa.repository.JpaRepository;
import spring.jpa.model.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long>{
	Page<Produit> findByDesignationLike(String mc,Pageable pageable);
	 Page<Produit> findByDesignationLikeAndActif(String mc, boolean actif, Pageable pageable);
	 
}
