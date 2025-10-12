package az.ingress.dao.response;

import az.ingress.dao.entity.Destination;
import az.ingress.dao.entity.Guide;
import az.ingress.dao.entity.Traveler;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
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
public class TourResponse {
  String name;
  String description;
  BigDecimal price;
  Date startDate;
  Date endDate;

  List<Destination> destinations;
  Set<Guide> guides;
  Set<Traveler> travelers;

}
