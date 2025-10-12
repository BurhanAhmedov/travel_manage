package az.ingress.service;

import az.ingress.dao.entity.Tour;
import az.ingress.dao.request.TourRequest;
import java.util.List;

public interface TourService {
  void createTour(TourRequest tourRequest);
  List<Tour> getAllTourByTraveler(Long travelerId);
}
