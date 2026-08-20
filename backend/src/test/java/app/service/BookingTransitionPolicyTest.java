package app.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import app.entity.Booking;
import app.exception.ApiException;
import app.repository.BookingRepository;
import java.time.OffsetDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.http.HttpStatus;

@ExtendWith(MockitoExtension.class)
class BookingTransitionPolicyTest {

    private static final Long ROOM_ID = 42L;
    private static final OffsetDateTime REQUESTED_START = OffsetDateTime.parse("2026-08-21T11:05:00+07:00");
    private static final OffsetDateTime REQUESTED_END = OffsetDateTime.parse("2026-08-21T12:00:00+07:00");

    @Mock
    private BookingRepository bookingRepository;

    private BookingTransitionPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new BookingTransitionPolicy(bookingRepository);
    }

    @ParameterizedTest
    @ValueSource(strings = {"PENDING", "APPROVED"})
    void rejectsSlotsHeldByBlockingStatuses(String status) {
        when(bookingRepository.findTransitionCandidates(
                ROOM_ID,
                REQUESTED_END.plusMinutes(15),
                REQUESTED_START.minusMinutes(15)
        )).thenReturn(List.of(bookingWithStatus(status)));

        ApiException exception = assertThrows(
                ApiException.class,
                () -> policy.ensureTransitionTimeIsAvailable(ROOM_ID, REQUESTED_START, REQUESTED_END)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatus());
        assertEquals("BOOKING_TIME_CONFLICT", exception.getCode());
        assertEquals("startTime", exception.getField());
    }

    @ParameterizedTest
    @ValueSource(strings = {"REJECTED", "CANCELLED"})
    void ignoresStatusesThatNoLongerHoldTheRoom(String status) {
        when(bookingRepository.findTransitionCandidates(
                ROOM_ID,
                REQUESTED_END.plusMinutes(15),
                REQUESTED_START.minusMinutes(15)
        )).thenReturn(List.of(bookingWithStatus(status)));

        assertDoesNotThrow(
                () -> policy.ensureTransitionTimeIsAvailable(ROOM_ID, REQUESTED_START, REQUESTED_END)
        );
    }

    @Test
    void expandsTheRequestedRangeByExactlyFifteenMinutes() {
        when(bookingRepository.findTransitionCandidates(
                ROOM_ID,
                REQUESTED_END.plusMinutes(15),
                REQUESTED_START.minusMinutes(15)
        )).thenReturn(List.of());

        policy.ensureTransitionTimeIsAvailable(ROOM_ID, REQUESTED_START, REQUESTED_END);

        verify(bookingRepository).findTransitionCandidates(
                ROOM_ID,
                OffsetDateTime.parse("2026-08-21T12:15:00+07:00"),
                OffsetDateTime.parse("2026-08-21T10:50:00+07:00")
        );
    }

    private Booking bookingWithStatus(String status) {
        Booking booking = new Booking();
        booking.setStatus(status);
        return booking;
    }
}
