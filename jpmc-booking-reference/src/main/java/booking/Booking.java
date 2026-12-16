package booking;

import java.time.LocalTime;

public record Booking(String bookingId, int partySize, LocalTime slot, Table table) {
}
