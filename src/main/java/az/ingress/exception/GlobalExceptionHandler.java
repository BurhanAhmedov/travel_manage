package az.ingress.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

  @ExceptionHandler({RuntimeException.class})
  public ResponseEntity<String> handleRuntimeException(
      RuntimeException exception) {
    log.error(exception.getMessage());
    return ResponseEntity.ok(exception.getMessage());
  }


  @ExceptionHandler({GuideExistsException.class})
  public ResponseEntity<HttpStatus> handleExistsGuideException(
      GuideExistsException exception) {
    log.error(exception.getMessage());
    return ResponseEntity.badRequest().build();
  }

  @ExceptionHandler({NoDataFoundException.class})
  public ResponseEntity<HttpStatus> handleNoDataFoundException(String message){
    log.error(message);
    return ResponseEntity.notFound().build();
  }

}
