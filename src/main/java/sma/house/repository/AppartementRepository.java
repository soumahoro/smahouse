package sma.house.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sma.house.domain.Appartement;

/**
 * Spring Data JPA repository for the Appartement entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AppartementRepository extends JpaRepository<Appartement, Long> {}
