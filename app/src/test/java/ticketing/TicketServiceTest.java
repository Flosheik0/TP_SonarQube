package ticketing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class TicketServiceTest {

    private static final double DELTA = 0.0001;

    private final TicketService ticketService = new TicketService();

    @Test
    void shouldReturnZeroWhenEventIsNull() {
        double total = ticketService.buyTicket(
                null,
                2,
                false,
                false,
                false,
                false,
                false,
                false,
                "SUMMER",
                "user@mail.com"
        );

        assertEquals(0.0, total, DELTA);
    }

    @Test
    void shouldReturnZeroWhenQuantityIsInvalid() {
        Event event = new Event(EventType.CONCERT, 10, 50);

        double total = ticketService.buyTicket(
                event,
                0,
                false,
                false,
                false,
                false,
                false,
                false,
                "SUMMER",
                "user@mail.com"
        );

        assertEquals(0.0, total, DELTA);
        assertEquals(10, event.getAvailableSeats());
    }

    @Test
    void shouldReturnZeroWhenNotEnoughSeats() {
        Event event = new Event(EventType.CONCERT, 1, 50);

        double total = ticketService.buyTicket(
                event,
                2,
                false,
                false,
                false,
                false,
                false,
                false,
                "SUMMER",
                "user@mail.com"
        );

        assertEquals(0.0, total, DELTA);
        assertEquals(1, event.getAvailableSeats());
    }

    @Test
    void shouldComputeConcertPriceWithSummerMultiplier() {
        Event event = new Event(EventType.CONCERT, 10, 50);

        double total = ticketService.buyTicket(
                event,
                2,
                false,
                false,
                false,
                false,
                false,
                false,
                "SUMMER",
                "user@mail.com"
        );

        assertEquals(120.0, total, DELTA);
        assertEquals(8, event.getAvailableSeats());
    }

    @Test
    void shouldComputeSportPriceWithWinterAndDiscounts() {
        Event event = new Event(EventType.SPORT, 20, 40);

        double total = ticketService.buyTicket(
                event,
                2,
                true,
                true,
                false,
                false,
                false,
                false,
                "WINTER",
                "user@mail.com"
        );

        assertEquals(56.7, total, DELTA);
        assertEquals(18, event.getAvailableSeats());
    }

    @Test
    void shouldNormalizeNegativeTotalToZero() {
        Event event = new Event(EventType.CONF, 10, 10);

        double total = ticketService.buyTicket(
                event,
                1,
                true,
                true,
                true,
                true,
                true,
                true,
                "AUTUMN",
                "user@mail.com"
        );

        assertEquals(0.0, total, DELTA);
        assertEquals(9, event.getAvailableSeats());
    }

    @Test
    void shouldHandleUnknownSeasonAsNeutralMultiplier() {
        Event event = new Event(EventType.CONCERT, 5, 30);

        double total = ticketService.buyTicket(
                event,
                1,
                false,
                false,
                false,
                false,
                false,
                false,
                "UNKNOWN",
                "user@mail.com"
        );

        assertEquals(30.0, total, DELTA);
        assertEquals(4, event.getAvailableSeats());
    }
}
