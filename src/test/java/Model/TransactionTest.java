package Model;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeAll;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TransactionTest {
    Transaction transaction;
    Category category;
    Account account;
    LocalDateTime now;

    @BeforeAll
    void init(){
        category = new Category("Groceries", TransactionType.EXPENSE);
        account = new Account("Salary", 1000.0);
        now = LocalDateTime.now().withSecond(0).withNano(0);
        transaction = new Transaction(TransactionType.EXPENSE, 50.0, now, category.getId(), account.getId(), "Bread + milk + water + cat food");
    }

    @Test
    void transactionConstructorTest(){
        Transaction newTransaction = new Transaction(TransactionType.INCOME, 2500.0, category.getId(), account.getId(), "");
        assertNotNull(newTransaction.getId());
    }

    @Test
    void transactionIdTest(){
        assertNotNull(transaction.getId());
    }

    @Test
    void transactionTypeTest(){
        assertEquals(TransactionType.EXPENSE, transaction.getType());
    }
    
    @Test
    void transactionAmountTest_1(){
        assertEquals(50, transaction.getAmount());
    }
    
    @Test
    void transactionAmountTest_2(){
        transaction.setAmount(60.0);
        assertEquals(60, transaction.getAmount());
    }
    
    @Test
    void transactionDateTest(){
        assertEquals(now, transaction.getDate());
    }

    @Test
    void transactionCategoryIdTest_1(){
        assertEquals(category.getId(), transaction.getCategoryId());
    }

    @Test
    void transactionCategoryIdTest_2(){
        Category newCategory = new Category("Rent", TransactionType.EXPENSE);
        transaction.setCategoryId(newCategory.getId());
        assertEquals(newCategory.getId(), transaction.getCategoryId());
    }

    @Test
    void transactionAccountIdTest_1(){
        assertEquals(account.getId(), transaction.getAccountId());
    }

    @Test
    void transactionAccountIdTest_2(){
        Account newAccount = new Account("Savings", 500.0);
        transaction.setAccountId(newAccount.getId());
        assertEquals(newAccount.getId(), transaction.getAccountId());
    }

    @Test
    void transactionDescriptionTest_1(){
        assertEquals("Bread + milk + water + cat food", transaction.getDescription());
    }

    @Test
    void transactionDescriptionTest_2(){
        transaction.setDescription("Bread + water");
        assertEquals("Bread + water", transaction.getDescription());
    }
}
