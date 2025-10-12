package az.ingress.dao.request;

import az.ingress.dao.entity.Destination;
import az.ingress.dao.entity.Traveler;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourRequest {

  String name;
  String description;
  BigDecimal price;
  Date startDate;
  Date endDate;
  Set<Destination> destinations;
  Set<Long> guides;
  Set<Traveler> travelers;

}
