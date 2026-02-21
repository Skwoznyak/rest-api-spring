package birukov.kirill.reservation.web;

import java.time.LocalDateTime;

public record ErrorResrponseDto(
        String message,
        LocalDateTime errorTime,
        String detailedMessage
) {

}
