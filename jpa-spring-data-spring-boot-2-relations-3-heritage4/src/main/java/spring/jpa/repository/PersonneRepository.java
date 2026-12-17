package spring.jpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import spring.jpa.model.Employe;
import spring.jpa.model.Personne;

public interface PersonneRepository extends JpaRepository<Personne, Long> {

	// Requête polymorphe : retourne les employés dont le stock est null
	List<Employe> findAllByStockIsNull();
}