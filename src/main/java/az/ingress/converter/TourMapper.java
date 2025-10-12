package az.ingress.converter;

import az.ingress.dao.entity.Tour;
import az.ingress.dao.request.TourRequest;
import org.springframework.stereotype.Component;

@Component
public class TourMapper {

 public Tour mapToEntity(TourRequest request){
    return Tour.builder()
        .name(request.getName())
        .price(request.getPrice())
        .description(request.getDescription())
        .endDate(request.getEndDate())
        .startDate(request.getStartDate())
        .destinations(request.getDestinations())
        .travelers(request.getTravelers())
        .build();
  }

}
