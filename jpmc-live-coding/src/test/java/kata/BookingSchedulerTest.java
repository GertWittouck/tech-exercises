package kata;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;

public class BookingSchedulerTest {

    private BookingScheduler scheduler;

    @Test
    public void bookTableForSlot() {
        BookingRequest bookingRequest = new BookingRequest(4, LocalTime.of(19, 0));

        Booking booking = scheduler.book(bookingRequest);

        assertThat(booking.status()).isEqualTo(BookingStatus.BOOKED);
    }
}
