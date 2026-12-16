package booking;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TableAllocator {

    private final List<Table> tablesBySmallestFirst;
    private final Map<Table, Map<LocalTime, Booking>> bookingsByTable = new HashMap<>();

    public TableAllocator(List<Table> tables) {
        // Smallest fitting table first, so big tables stay free for big parties.
        this.tablesBySmallestFirst = tables.stream()
                .sorted(Comparator.comparingInt(Table::capacity).thenComparingInt(Table::number))
                .toList();
        tables.forEach(table -> bookingsByTable.put(table, new HashMap<>()));
    }

    public Booking book(BookingRequest request) {
        LocalTime slot = request.slotTime();
        if (slot.getMinute() != 0 || slot.getSecond() != 0) {
            throw new BookingRejectedException(request.bookingId(), "slot %s is not on the hour".formatted(slot));
        }
        Table table = tablesBySmallestFirst.stream()
                .filter(t -> t.capacity() >= request.partySize())
                .filter(t -> isFree(t, slot))
                .findFirst()
                .orElseThrow(() -> new BookingRejectedException(request.bookingId(),
                        "no free table for %d guests at %s".formatted(request.partySize(), slot)));

        Booking booking = new Booking(request.bookingId(), request.partySize(), slot, table);
        bookingsByTable.get(table).put(slot, booking);
        return booking;
    }

    public boolean isFree(Table table, LocalTime slot) {
        return !bookingsFor(table).stream().anyMatch(b -> b.slot().equals(slot));
    }

    public List<Booking> bookingsFor(Table table) {
        Map<LocalTime, Booking> bookings = bookingsByTable.get(table);
        if (bookings == null) {
            throw new IllegalArgumentException("Unknown table " + table.number());
        }
        List<Booking> result = new ArrayList<>(bookings.values());
        result.sort(Comparator.comparing(Booking::slot));
        return List.copyOf(result);
    }
}
