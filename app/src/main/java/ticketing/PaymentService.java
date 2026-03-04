package ticketing;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Handles payment processing.
 */
public class PaymentService {

    private static final Logger LOGGER = Logger.getLogger(PaymentService.class.getName());

    /**
     * Processes payment for a given amount.
     *
     * @param amount amount to pay
     * @return true when payment succeeds
     */
    public boolean pay(double amount) {
        LOGGER.log(Level.INFO, "Paying {0} €", amount);
        return true;
    }
}
