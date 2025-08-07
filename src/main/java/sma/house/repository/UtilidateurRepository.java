package sma.house.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sma.house.domain.Utilidateur;

/**
 * Spring Data JPA repository for the Utilidateur entity.
 */
@SuppressWarnings("unused")
@Repository
public interface UtilidateurRepository extends JpaRepository<Utilidateur, Long> {}
