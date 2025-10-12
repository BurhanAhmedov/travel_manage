package az.ingress.repository;

import az.ingress.dao.entity.Tour;

import java.util.Date;
import java.util.List;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TourRepository extends JpaRepository<Tour,Long> {

  @Query("""
        SELECT COUNT(t) > 0
        FROM Tour t
        JOIN t.guides g
        WHERE g.id IN :guideIds
          AND t.startDate <= :endDate
          AND t.endDate >= :beginDate
    """)
  boolean existsGuideDateRange(
      @Param("guideIds") Set<Long> guideIds,
      @Param("beginDate") Date beginDate,
      @Param("endDate") Date endDate);

}
