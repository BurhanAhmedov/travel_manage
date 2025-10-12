package az.ingress.repository;

import az.ingress.dao.entity.Passport;
import az.ingress.dao.entity.Traveler;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassportRepository extends JpaRepository<Passport,Long> {

}
