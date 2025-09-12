package util;

import com.example.util.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {

    BankAccount account;

    @BeforeEach
    void setup() {
        account = new BankAccount();
    }

    @Test
    void testDepositPositiveAmount() {
        account.deposit(100);
        assertEquals(100, account.getBalance());
    }

    @Test
    void testDepositNegativeOrZero() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50));
    }

    @Test
    void testWithdrawWithinBalance() {
        account.deposit(200);
        account.withdraw(100);
        assertEquals(100, account.getBalance());
    }

    @Test
    void testWithdrawMoreThanBalance() {
        account.deposit(50);
        assertThrows(IllegalStateException.class, () -> account.withdraw(100));
    }
}
