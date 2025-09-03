package Model;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class AccountTest {
    Account account;

    @BeforeAll
    void init(){
        account = new Account("Salary", 1000.0);
    }

    @Test
    void accountIdTest(){
        assertNotNull(account.getId());
    }

    @Test
    void accountNameTest_1(){
        assertEquals("Salary", account.getName());
    }

    @Test
    void accountNameTest_2(){
        account.setName("Savings");
        assertEquals("Savings", account.getName());
    }

    @Test
    void accountBalanceTest_1(){
        assertEquals(1000.0, account.getBalance());
    }

    @Test
    void accountBalanceTest_2(){
        account.setBalance(150.0);
        assertEquals(150, account.getBalance());
    }

}
