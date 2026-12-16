package kata;

import java.time.LocalTime;
import java.util.UUID;

public record Booking(
        UUID bookingId,
        LocalTime start,
        TableSetup tableSetup,
        BookingStatus status) {
}
