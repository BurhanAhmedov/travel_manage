package az.ingress.validator;

import az.ingress.dao.request.TourRequest;
import az.ingress.exception.GuideExistsException;
import az.ingress.repository.TourRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RequestValidator {

  private final TourRepository tourRepository;

  public void validateGuide(TourRequest request) {
    final boolean existsGuide = tourRepository.existsGuideDateRange(
        request.getGuides(),
        request.getStartDate(),
        request.getEndDate()
    );

    if (existsGuide) {
      throw new GuideExistsException(String.format(" '%s' Guide exists between dates '%s' - '%s'"
          , request.getGuides()
          , request.getStartDate()
          , request.getEndDate()));
    }

  }

}

