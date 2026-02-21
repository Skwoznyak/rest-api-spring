package birukov.kirill.reservation.web;


import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger((GlobalExceptionHandler.class));

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResrponseDto> handleGenericExcerption(
            Exception e
    ) {
        log.error("Handler exception", e);

        var errorDto = new ErrorResrponseDto(
                "Internal server error",
                LocalDateTime.now(),
                e.getMessage()

        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorDto);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResrponseDto> handleEntityNotFoundException(
            EntityNotFoundException e
    ) {
        log.error("Handler entityNotFoundException", e);

        var errorDto = new ErrorResrponseDto(
                "Entity not found",
                LocalDateTime.now(),
                e.getMessage()

        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorDto);
    }

    @ExceptionHandler(exception = {
            IllegalArgumentException.class,
            IllegalStateException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<ErrorResrponseDto> handleBadRequest(
            Exception e
    ) {
        log.error("Handler handleBadRequest", e);

        var errorDto = new ErrorResrponseDto(
                "Bad request",
                LocalDateTime.now(),
                e.getMessage()

        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorDto);
    }

}
