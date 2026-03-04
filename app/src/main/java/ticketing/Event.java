package ticketing;

/**
 * Represents an event with remaining seats and ticket pricing.
 */
public class Event {
    private final EventType type;
    private int availableSeats;
    private final double price;

    /**
     * Creates an event.
     *
     * @param type event type
     * @param availableSeats available seats for purchase
     * @param price unit ticket price
     */
    public Event(EventType type, int availableSeats, double price) {
        this.type = type;
        this.availableSeats = availableSeats;
        this.price = price;
    }

    /**
     * @return event type
     */
    public EventType getType() {
        return type;
    }

    /**
     * @return number of seats still available
     */
    public int getAvailableSeats() {
        return availableSeats;
    }

    /**
     * @return unit ticket price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Removes seats after a successful purchase.
     *
     * @param quantity number of seats to remove
     */
    public void removeSeats(int quantity) {
        this.availableSeats -= quantity;
    }
}
