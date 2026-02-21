package birukov.kirill.reservation.reservations.availability;

import birukov.kirill.reservation.reservations.ReservationRepository;
import birukov.kirill.reservation.reservations.ReservationStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationAvailabilityService {

    private static final Logger log = LoggerFactory.getLogger(ReservationAvailabilityService.class);

    private ReservationRepository repository;

    public ReservationAvailabilityService(ReservationRepository repository) {
        this.repository = repository;
    }

    public boolean isReservationAvailable(
            Long roomId,
            LocalDate startDate,
            LocalDate endDate
    ) {

        if (!endDate.isAfter(startDate)){
            throw new IllegalArgumentException("Start date must be 1 day earlier than end date");
        }

        List<Long> conflictingIds = repository.findCondlictReservationIds(
                roomId,
                startDate,
                endDate,
                ReservationStatus.APPROVED
        );
        if (conflictingIds.isEmpty()) {
            return true;
        }

        log.info("Conflict with: Ids={}", conflictingIds);
        return false;
    }
}
