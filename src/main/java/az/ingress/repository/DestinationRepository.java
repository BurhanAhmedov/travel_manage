package az.ingress.repository;

import az.ingress.dao.entity.Destination;
import az.ingress.dao.entity.Guide;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DestinationRepository extends JpaRepository<Destination,Long> {

}
