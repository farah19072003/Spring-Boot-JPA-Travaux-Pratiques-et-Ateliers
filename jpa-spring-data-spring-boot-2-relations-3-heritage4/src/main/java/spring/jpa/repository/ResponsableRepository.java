
package spring.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import spring.jpa.model.Responsable;

public interface ResponsableRepository
        extends JpaRepository<Responsable, Long> {
}
