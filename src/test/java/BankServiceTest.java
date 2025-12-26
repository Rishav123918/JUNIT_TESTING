import org.example.BankService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankServiceTest {
    @Test
    void transferSuccess() {
        BankService service = new BankService();

        int result = service.transfer(1000, 200);

        assertEquals(800, result);
    }

    @Test
    void transferFailsWhenAmountGreaterThanBalance() {
        BankService service = new BankService();

        IllegalArgumentException ex=assertThrows(IllegalArgumentException.class, () -> {
            service.transfer(100, 500);
        });
        System.out.println(ex.getMessage());
    }
}
