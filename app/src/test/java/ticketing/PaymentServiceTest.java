package ticketing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PaymentServiceTest {

	@DisplayName("Test Total")
	@Test
	void test_get_total() {
		PaymentService paymentService = new PaymentService();
		var res = paymentService.pay(100);
		assertEquals(true, res);
	}

}
