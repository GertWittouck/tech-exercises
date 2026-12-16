package kata;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class BookingScheduler {

   private final Set<TableSetup> tableSetup;

   private final Map<LocalTime, List<Booking>> bookings;

   public BookingScheduler(Set<TableSetup> tableSetup) {
        this.tableSetup = tableSetup.stream().sorted((tb1, tb2) -> tb1.capacity() <= tb2.capacity() ? 1 : -1 ).collect(Collectors.toSet());
        this.bookings = new ConcurrentHashMap<>();
   }

   public Booking book(BookingRequest bookingRequest) {
       Optional<TableSetup> optimalTableSetup = findOptimalTableSetup(bookingRequest);

       if (optimalTableSetup.isPresent()) {

           bookings.computeIfAbsent(
                   bookingRequest.localTime(),
                   startTime -> bookings.getOrDefault(new Booking(UUID.randomUUID(), startTime, optimalTableSetup.get(), BookingStatus.BOOKED), new ArrayList<>()));

       }

       throw new NoTablesAvailableException(bookingRequest.localTime());
   }

   private Optional<TableSetup> findOptimalTableSetup(BookingRequest bookingRequest) {
       List<Booking> existingBookings = bookings.getOrDefault(bookingRequest, new ArrayList<>());

       Set<TableSetup> unavailableTables = existingBookings.stream()
               .map(Booking::tableSetup)
               .collect(Collectors.toSet());

       return tableSetup.stream()
               .filter(tb -> !unavailableTables.contains(tb))
               .filter( tb -> bookingRequest.partySize() <= tb.capacity())
               .findFirst();
   }
}
