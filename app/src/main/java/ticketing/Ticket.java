package ticketing;

/**
 * Represents a ticket purchase.
 */
public class Ticket {
    private final Event event;
    private final int quantity;
    private final double total;

    /**
     * Creates a ticket.
     *
     * @param event purchased event
     * @param quantity number of tickets
     * @param total total paid amount
     */
    public Ticket(Event event, int quantity, double total) {
        this.event = event;
        this.quantity = quantity;
        this.total = total;
    }

    /**
     * @return purchased event
     */
    public Event getEvent() {
        return event;
    }

    /**
     * @return number of tickets purchased
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * @return total paid amount
     */
    public double getTotal() {
        return total;
    }
}
