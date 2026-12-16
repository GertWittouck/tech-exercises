package kata;

import java.time.LocalTime;

public class NoTablesAvailableException extends RuntimeException {

    private static final String MESSAGE = "There are no available tables for the timeslot starting at %s";

    public NoTablesAvailableException(LocalTime bookingStartSlot) {
        super(MESSAGE.formatted(bookingStartSlot));
    }
}
