package booking;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public record BookingRequest(String bookingId, int partySize, String slot) {

    /** Parses one input line: bookingId,partySize,slot */
    public static BookingRequest parse(String line) {
        String[] fields = line.split(",");
        if (fields.length != 3) {
            throw new IllegalArgumentException("Expected <bookingId>,<partySize>,<slot> but got: " + line);
        }
        return new BookingRequest(fields[0].trim(), Integer.parseInt(fields[1].trim()), fields[2].trim());
    }

    LocalTime slotTime() {
        try {
            return LocalTime.parse(slot);
        } catch (DateTimeParseException e) {
            throw new BookingRejectedException(bookingId, "slot '%s' is not a valid HH:mm time".formatted(slot));
        }
    }
}
