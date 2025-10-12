package az.ingress.service.impl;

import az.ingress.converter.TourMapper;
import az.ingress.dao.entity.Guide;
import az.ingress.dao.entity.Tour;
import az.ingress.dao.request.TourRequest;
import az.ingress.exception.NoDataFoundException;
import az.ingress.repository.GuideRepository;
import az.ingress.repository.TourRepository;
import az.ingress.service.TourService;
import az.ingress.validator.RequestValidator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TourServiceImpl implements TourService {

  private final TourRepository tourRepository;
  private final GuideRepository guideRepository;
  private final TourMapper tourMapper;
  private final RequestValidator requestValidator;

  @Override
  public void createTour(TourRequest tourRequest) {
    requestValidator.validateGuide(tourRequest);
    final var guides = guideRepository.findAllById(tourRequest.getGuides());
    if (guides == null || guides.isEmpty())
      throw new NoDataFoundException(String.format("Guides not found '%s'", guides));
    final Tour tour = tourMapper.mapToEntity(tourRequest);
    final var guidesSet = new HashSet<>(guides);
    tour.setGuides(guidesSet);
    tourRepository.save(tour);
  }

  @Override
  public List<Tour> getAllTourByTraveler(Long travelerId) {
    return tourRepository.findAllByTraveler(travelerId);
  }
}
