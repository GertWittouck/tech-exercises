package booking;

public class BookingRejectedException extends RuntimeException {

    private final String bookingId;

    public BookingRejectedException(String bookingId, String reason) {
        super("Booking %s rejected: %s".formatted(bookingId, reason));
        this.bookingId = bookingId;
    }

    public String bookingId() {
        return bookingId;
    }
}
