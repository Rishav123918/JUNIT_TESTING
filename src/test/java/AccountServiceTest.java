import org.example.AccountService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class AccountServiceTest {
    AccountService service;
    @BeforeEach
    void setup() {
        service = new AccountService();
        System.out.println("Before each test");
    }

    @AfterEach
    void tearDown() {
        System.out.println("After each test");
    }

    @Test
    void depositSuccess() {
        int result = service.deposit(1000, 500);
        assertEquals(1500, result);
    }

    @Test
    void depositFailsForNegativeAmount() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () ->
                        service.deposit(1000, -100)
                );

        assertEquals("Invalid deposit amount", ex.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {100,200,300})
    void multipledepositeaccount(int amount)
    {
        int result=service.deposit(1000,amount);
        assertTrue(result > 100);
    }

    @RepeatedTest(3)
    void repeatedDepositTest() {
        int result = service.deposit(100, 50);
        assertEquals(150, result);
    }

    @Test
    @Timeout(1)
    void withdrawShouldCompleteWithinTime() {
        service.withdraw(1000, 100);
    }

    @Disabled("Feature under development")
    @Test
    void futureFeatureTest() {
        fail("This should not run");
    }


}
