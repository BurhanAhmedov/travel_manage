package az.ingress.repository;

import az.ingress.dao.entity.Guide;
import az.ingress.dao.entity.Passport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuideRepository extends JpaRepository<Guide,Long> {

}
