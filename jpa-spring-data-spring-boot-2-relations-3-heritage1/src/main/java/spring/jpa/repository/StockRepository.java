
package spring.jpa.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import spring.jpa.model.Stock;

public interface StockRepository extends JpaRepository<Stock, Long> {

    @EntityGraph(attributePaths = "employes")
    Stock findByAdresse(String adresse);
}
