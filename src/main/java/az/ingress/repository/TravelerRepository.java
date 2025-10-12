package az.ingress.repository;

import az.ingress.dao.entity.Traveler;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelerRepository extends JpaRepository<Traveler,Long> {

}
