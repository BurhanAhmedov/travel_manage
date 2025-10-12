package az.ingress.controller;

import az.ingress.dao.request.TourRequest;
import az.ingress.service.TourService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/tour")
@RequiredArgsConstructor
public class TourController {
    private final TourService tourService;

    @PostMapping()
    public ResponseEntity<HttpStatus> createTour(@RequestBody TourRequest request) {
        tourService.createTour(request);
        return ResponseEntity.ok(HttpStatus.CREATED);
    }
}