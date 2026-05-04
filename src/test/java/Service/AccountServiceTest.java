package Service;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import Model.Account;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AccountServiceTest {
    List<Account> accountList;
    AccountService service;

    @BeforeEach
    void init(){
        service = AccountService.getInstance();
        service.setPersistEnabled(false);
        service.clear();
        service.createAccount("Salary", 1000.0);
        accountList = service.getAccountList();
    }

    @Test
    void accountCreationTest_1(){
        assertEquals(1, accountList.size());
        assertNotNull(accountList.get(0).getId());
    }
    
    @Test
    void accountCreationTest_2(){
        service.createAccount("Savings", 2500.0);
        assertEquals(2, accountList.size());
    }

    @Test
    void accountIdTest(){
        String id = accountList.get(0).getId();
        assertNotNull(service.getAccountById(id));
    }

    @Test
    void accountNameTest(){
        String id = accountList.get(0).getId();
        assertEquals("Salary", service.getAccountById(id).getName());
        service.updateAccountName(id, "Cash");
        assertEquals("Cash", service.getAccountById(id).getName());
    }

    @Test
    void accountBalanceTest(){
        String id = accountList.get(0).getId();
        assertEquals(1000, service.getAccountById(id).getBalance());
        service.updateAccountBalance(id, 500.0);
        assertEquals(500, service.getAccountById(id).getBalance());
    }

    @Test
    void transferTest(){
        service.createAccount("Savings", 2500.0);
        String fromId = accountList.get(0).getId();
        String toId = accountList.get(1).getId();
        assertEquals(2500, service.getAccountById(toId).getBalance());
        assertEquals(1000, service.getAccountById(fromId).getBalance());
        service.transfer(fromId, toId, 50.0);
        assertEquals(2550, service.getAccountById(toId).getBalance());
        assertEquals(950, service.getAccountById(fromId).getBalance());
    }

    @Test
    void totalBalanceTest(){
        service.createAccount("Savings", 2500.0);
        assertEquals(3500, service.totalBalance());
    }

    @Test
    void withdrawTest(){
        String id = accountList.get(0).getId();
        service.withdraw(id, 50.0);
        assertEquals(950, service.getAccountById(id).getBalance());
    }

    @Test
    void depositeTest(){
        String id = accountList.get(0).getId();
        service.deposite(id, 50.0);
        assertEquals(1050, service.getAccountById(id).getBalance());
    }    

    @Test
    void accountDeletionTest(){
        String id = accountList.get(0).getId();
        service.deleteAccount(id);
        assertNull(service.getAccountById(id));
    }
}
