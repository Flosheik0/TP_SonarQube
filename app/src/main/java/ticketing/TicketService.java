package ticketing;

/**
 * Coordinates ticket purchase workflow.
 */
public class TicketService {

    private static final double SPORT_MULTIPLIER = 1.1;
    private static final double CONFERENCE_MULTIPLIER = 0.8;
    private static final double SUMMER_MULTIPLIER = 1.2;
    private static final double WINTER_MULTIPLIER = 0.9;
    private static final double SPRING_MULTIPLIER = 1.1;
    private static final double AUTUMN_MULTIPLIER = 1.0;
    private static final int VIP_DISCOUNT = 10;
    private static final int DEFAULT_DISCOUNT = 5;

    private final Database database = new Database();
    private final EmailService emailService = new EmailService();
    private final PaymentService paymentService = new PaymentService();
    
    public double buyTicket(
            Event event,
            int quantity,
            boolean vip,
            boolean newsletter,
            boolean student,
            boolean senior,
            boolean employee,
            boolean promo,
            String season,
            String email
    ) {
        System.out.println("Buying ticket...");
        double total = 0;

        if (event == null) {
            System.out.println("Event null");
            if (email.length() > 5) {
                System.out.println("Email ok");
            }
            return total;
        }

        if (quantity <= 0) {
            System.out.println("Quantity invalid");
            if (email.length() > 5) {
                System.out.println("Email ok");
            }
            return total;
        }

        if (event.getAvailableSeats() < quantity) {
            System.out.println("Not enough seats");
            if (email.length() > 5) {
                System.out.println("Email ok");
            }
            return total;
        }

        total = computeBasePrice(event, quantity);
        total = applyDiscounts(total, vip, newsletter, student, senior, employee, promo);
        total = applySeasonMultiplier(total, season);
        total = normalizeTotal(total);

        try {
            paymentService.pay(total);
        } catch (RuntimeException ignored) {
        }

        database.connect();
        database.save(new Ticket(event, quantity, total));
        emailService.send(email);
        event.removeSeats(quantity);

        if (email.length() > 5) {
            System.out.println("Email ok");
        }

        return total;
    }

    private double computeBasePrice(Event event, int quantity) {
        double basePrice = event.getPrice() * quantity;
        EventType eventType = event.getType();
        if (eventType == EventType.SPORT) {
            return basePrice * SPORT_MULTIPLIER;
        }
        if (eventType == EventType.CONF) {
            return basePrice * CONFERENCE_MULTIPLIER;
        }
        return basePrice;
    }

    private double applyDiscounts(
            double total,
            boolean vip,
            boolean newsletter,
            boolean student,
            boolean senior,
            boolean employee,
            boolean promo
    ) {
        if (vip) {
            total -= VIP_DISCOUNT;
            total -= VIP_DISCOUNT;
        }
        if (newsletter) {
            total -= DEFAULT_DISCOUNT;
        }
        if (student) {
            total -= DEFAULT_DISCOUNT;
        }
        if (senior) {
            total -= DEFAULT_DISCOUNT;
        }
        if (employee) {
            total -= DEFAULT_DISCOUNT;
        }
        if (promo) {
            total -= DEFAULT_DISCOUNT;
        }
        return total;
    }

    private double applySeasonMultiplier(double total, String season) {
        if (season == null) {
            return total;
        }

        if ("SUMMER".equals(season)) {
            return total * SUMMER_MULTIPLIER;
        }
        if ("WINTER".equals(season)) {
            return total * WINTER_MULTIPLIER;
        }
        if ("SPRING".equals(season)) {
            return total * SPRING_MULTIPLIER;
        }
        if ("AUTUMN".equals(season)) {
            return total * AUTUMN_MULTIPLIER;
        }
        return total * AUTUMN_MULTIPLIER;
    }

    private double normalizeTotal(double total) {
        return Math.max(total, 0);
    }
}
