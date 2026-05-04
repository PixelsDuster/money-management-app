package Service;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import Model.Transaction;
import Model.TransactionType;

import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class TransactionServiceTest {
    TransactionService service;
    List<Transaction> transactionList;
    CategoryService categoryService;
    String categoryId;
    AccountService accountService;
    String accountId;

    @BeforeAll
    void init0(){
        accountService = AccountService.getInstance();
        accountService.setPersistEnabled(false);
        categoryService = CategoryService.getInstance();
        categoryService.setPersistEnabled(false);
        accountService.createAccount("Salary", 1000.0);
        categoryService.createCategory("Groceries", TransactionType.EXPENSE);
    }

    @BeforeEach
    void init(){
        service = TransactionService.getInstance();
        service.setPersistEnabled(false);
        service.clear();
        categoryId = categoryService.getCategoryList().get(0).getId();
        accountId = accountService.getAccountList().get(0).getId();
        service.createTransaction(TransactionType.EXPENSE, 20.0, categoryId, accountId, "");
        transactionList = service.getTransactionList();
    }

    @Test
    void transactionCreationTest_1(){
        assertEquals(1, transactionList.size());
        assertNotNull(transactionList.get(0).getId());
    }
    
    @Test
    void categoryCreationTest_2(){
        service.createTransaction(TransactionType.EXPENSE, 50.0, categoryId, accountId, "transaction 2");
        assertEquals(2, transactionList.size());
    }

    @Test
    void transactionIdTest(){
        String id = transactionList.get(0).getId();
        assertNotNull(service.getTransactionById(id));
    }

    @Test
    void transactionAccountTest_1(){
        assertEquals(1, service.getTransactionByAccount(accountId).size());
    }

    @Test
    void transactionAccountTest_2(){
        assertEquals(accountId, transactionList.get(0).getAccountId());
        accountService.createAccount("Savings", 2500.0);
        String newAccountId = accountService.getAccountList().get(1).getId();
        service.updateTransactionAccount(transactionList.get(0).getId(), newAccountId);
        assertEquals(newAccountId, transactionList.get(0).getAccountId());
    }
    
    @Test
    void transactionCategoryTest_1(){
        assertEquals(1, service.getTransactionByCategory(categoryId).size());
    }

    @Test
    void transactionCategoryTest_2(){
        assertEquals(categoryId, transactionList.get(0).getCategoryId());
        categoryService.createCategory("Rent", TransactionType.EXPENSE);
        String newCategoryId = categoryService.getCategoryList().get(1).getId();
        service.updateTransactionCategory(transactionList.get(0).getId(), newCategoryId);
        assertEquals(newCategoryId, transactionList.get(0).getCategoryId());
    }

    @Test
    void transactionTypeTest(){
        assertEquals(1, service.getTransactionByType(TransactionType.EXPENSE).size());
        assertEquals(0, service.getTransactionByType(TransactionType.INCOME).size());    
    }

    @Test
    void transactionAmountTest(){
        assertEquals(20, transactionList.get(0).getAmount());
        service.updateTransactionAmount(transactionList.get(0).getId(), 50.0);
        assertEquals(50, transactionList.get(0).getAmount());
    }

    @Test
    void transactionDescriptionTest(){
        service.updateTransactionDescription(transactionList.get(0).getId(), "Transaction 1");
        assertEquals("Transaction 1", transactionList.get(0).getDescription());
    }

    @Test
    void transactionDeletionTest(){
        String transactionId = transactionList.get(0).getId();
        service.deleteTransaction(transactionId);
        assertNull(service.getTransactionById(transactionId));
    }


    @Test
    void createTransactionWithNullAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> 
            service.createTransaction(TransactionType.EXPENSE, null, categoryId, accountId, "invalid")
        );
    }

    @Test
    void createTransactionWithNegativeAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> 
            service.createTransaction(TransactionType.EXPENSE, -10.0, categoryId, accountId, "invalid")
        );
    }

    @Test
    void createTransactionWithInvalidAccountThrows() {
        assertThrows(IllegalArgumentException.class, () -> 
            service.createTransaction(TransactionType.EXPENSE, 50.0, categoryId, "fakeAccountId", "invalid")
        );
    }

    @Test
    void createTransactionWithInvalidCategoryThrows() {
        assertThrows(IllegalArgumentException.class, () -> 
            service.createTransaction(TransactionType.EXPENSE, 50.0, "fakeCategoryId", accountId, "invalid")
        );
    }

    @Test
    void updateTransactionAmountWithZeroThrows() {
        String id = transactionList.get(0).getId();
        assertThrows(IllegalArgumentException.class, () -> 
            service.updateTransactionAmount(id, 0.0)
        );
    }

    @Test
    void updateTransactionAmountWithNullThrows() {
        String id = transactionList.get(0).getId();
        assertThrows(IllegalArgumentException.class, () -> 
            service.updateTransactionAmount(id, null)
        );
    }

}
