package app.service;

import app.entity.Booking;
import app.exception.ApiException;
import app.repository.BookingRepository;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.Locale;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class BookingTransitionPolicy {

    private static final Duration MINIMUM_TRANSITION_TIME = Duration.ofMinutes(15);
    private static final Set<String> BLOCKING_STATUSES = Set.of("PENDING", "APPROVED");

    private final BookingRepository bookingRepository;

    public BookingTransitionPolicy(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public void ensureTransitionTimeIsAvailable(
            Long roomId,
            OffsetDateTime requestedStart,
            OffsetDateTime requestedEnd
    ) {
        OffsetDateTime blockedFrom = requestedStart.minus(MINIMUM_TRANSITION_TIME);
        OffsetDateTime blockedUntil = requestedEnd.plus(MINIMUM_TRANSITION_TIME);

        boolean hasConflict = bookingRepository
                .findTransitionCandidates(roomId, blockedUntil, blockedFrom)
                .stream()
                .map(Booking::getStatus)
                .anyMatch(BookingTransitionPolicy::blocksRoom);

        if (hasConflict) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    "BOOKING_TIME_CONFLICT",
                    "Khung giờ này cần cách booking liền trước hoặc liền sau ít nhất 15 phút.",
                    "startTime"
            );
        }
    }

    private static boolean blocksRoom(String status) {
        return status != null && BLOCKING_STATUSES.contains(status.toUpperCase(Locale.ROOT));
    }
}
