package booking;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TableAllocatorTest {

    private static final Table TABLE_1 = new Table(1, 4);
    private static final Table TABLE_2 = new Table(2, 2);
    private static final Table TABLE_3 = new Table(3, 8);
    private static final LocalTime SEVEN_PM = LocalTime.of(19, 0);

    private final TableAllocator allocator = new TableAllocator(List.of(TABLE_1, TABLE_2, TABLE_3));

    @Nested
    class Rule1_TableFitsParty {

        @Test
        void assignsTheSmallestTableThatFits() {
            assertThat(allocator.book(BookingRequest.parse("b1,3,19:00")).table()).isEqualTo(TABLE_1);
        }

        @Test
        void exactCapacityFits() {
            assertThat(allocator.book(BookingRequest.parse("b1,2,19:00")).table()).isEqualTo(TABLE_2);
        }

        @Test
        void rejectsPartyLargerThanEveryTable() {
            assertThatThrownBy(() -> allocator.book(BookingRequest.parse("b1,9,19:00")))
                    .isInstanceOf(BookingRejectedException.class);
        }
    }

    @Nested
    class Rule2_TableIsFree {

        @Test
        void usesNextFittingTableWhenSmallestIsTaken() {
            allocator.book(BookingRequest.parse("b1,4,19:00"));

            assertThat(allocator.book(BookingRequest.parse("b2,4,19:00")).table()).isEqualTo(TABLE_3);
        }

        @Test
        void sameTableCanBeBookedInADifferentSlot() {
            allocator.book(BookingRequest.parse("b1,4,19:00"));

            assertThat(allocator.book(BookingRequest.parse("b2,4,20:00")).table()).isEqualTo(TABLE_1);
        }
    }

    @Nested
    class Rule3_Rejections {

        @Test
        void rejectsSlotNotOnTheHour() {
            assertThatThrownBy(() -> allocator.book(BookingRequest.parse("b1,2,19:30")))
                    .isInstanceOf(BookingRejectedException.class)
                    .hasMessageContaining("not on the hour");
        }

        @Test
        void rejectsInvalidTime() {
            assertThatThrownBy(() -> allocator.book(BookingRequest.parse("b1,2,25:00")))
                    .isInstanceOf(BookingRejectedException.class);
        }

        @Test
        void rejectedBookingIsNotStored() {
            allocator.book(BookingRequest.parse("b1,8,19:00"));
            assertThatThrownBy(() -> allocator.book(BookingRequest.parse("b2,8,19:00")))
                    .isInstanceOf(BookingRejectedException.class);

            assertThat(allocator.bookingsFor(TABLE_3)).extracting(Booking::bookingId).containsExactly("b1");
        }
    }

    @Nested
    class Rule4_Queries {

        @Test
        void tableIsFreeUntilBooked() {
            assertThat(allocator.isFree(TABLE_1, SEVEN_PM)).isTrue();

            allocator.book(BookingRequest.parse("b1,4,19:00"));

            assertThat(allocator.isFree(TABLE_1, SEVEN_PM)).isFalse();
            assertThat(allocator.isFree(TABLE_1, LocalTime.of(20, 0))).isTrue();
        }

        @Test
        void listsATablesBookingsInSlotOrder() {
            allocator.book(BookingRequest.parse("b1,4,21:00"));
            allocator.book(BookingRequest.parse("b2,4,18:00"));

            assertThat(allocator.bookingsFor(TABLE_1)).extracting(Booking::bookingId).containsExactly("b2", "b1");
        }
    }

    @Test
    void givenTheExampleInput_whenProcessedInOrder_thenMatchesExpectedBehaviour() {
        assertThat(allocator.book(BookingRequest.parse("booking-001,4,19:00")).table()).isEqualTo(TABLE_1);
        assertThat(allocator.book(BookingRequest.parse("booking-002,2,19:00")).table()).isEqualTo(TABLE_2);
        assertThat(allocator.book(BookingRequest.parse("booking-003,6,19:00")).table()).isEqualTo(TABLE_3);
        assertThat(allocator.book(BookingRequest.parse("booking-004,4,20:00")).table()).isEqualTo(TABLE_1);
        assertThatThrownBy(() -> allocator.book(BookingRequest.parse("booking-005,4,19:00")))
                .isInstanceOf(BookingRejectedException.class);
    }
}
