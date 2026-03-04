package ticketing;

/**
 * Simulates database access for ticket persistence.
 */
public class Database {

    /**
     * Simulates opening a database connection.
     */
    public void connect() {
        System.out.println("Connecting database...");
    }

    /**
     * Simulates saving a ticket.
     *
     * @param ticket ticket to save
     */
    public void save(Ticket ticket) {
        System.out.println("Saving ticket: " + ticket.getTotal());
    }
}
