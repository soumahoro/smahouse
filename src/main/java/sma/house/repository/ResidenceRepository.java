package sma.house.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import sma.house.domain.Residence;

/**
 * Spring Data JPA repository for the Residence entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ResidenceRepository extends JpaRepository<Residence, Long> {}
