package Service;

import Model.Account;
import Model.Category;
import Model.Transaction;
import Model.TransactionType;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StorageServiceTest {

    private StorageService storageService;

    @TempDir
    Path tempDir; // JUnit 5 will provide a temporary directory

    @BeforeEach
    void setUp() {
        storageService = StorageService.getInstance();

        // Override file paths for testing
        storageService.setAccountsPath(tempDir.resolve("accounts.json").toString());
        storageService.setCategoriesPath(tempDir.resolve("categories.json").toString());
        storageService.setTransactionsPath(tempDir.resolve("transactions.json").toString());
    }

    @Test
    void testSaveAndLoadAccounts() {
        List<Account> accounts = new ArrayList<>();
        accounts.add(new Account("Alice", 100.0));
        accounts.add(new Account("Bob", 200.0));

        storageService.saveAccounts(accounts);

        List<Account> loadedAccounts = storageService.loadAccounts();
        assertEquals(accounts.size(), loadedAccounts.size());
        assertEquals(accounts.get(0).getName(), loadedAccounts.get(0).getName());
        assertEquals(accounts.get(1).getBalance(), loadedAccounts.get(1).getBalance());
    }

    @Test
    void testSaveAndLoadCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Food", TransactionType.EXPENSE));
        categories.add(new Category("Salary", TransactionType.INCOME));

        storageService.saveCategories(categories);

        List<Category> loadedCategories = storageService.loadCategories();
        assertEquals(categories.size(), loadedCategories.size());
        assertEquals(categories.get(0).getName(), loadedCategories.get(0).getName());
        assertEquals(categories.get(1).getType(), loadedCategories.get(1).getType());
    }

    @Test
    void testSaveAndLoadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(TransactionType.INCOME, 500.0, "cat1", "acc1", "Salary"));
        transactions.add(new Transaction(TransactionType.EXPENSE, 50.0, "cat2", "acc2", "Groceries"));

        storageService.saveTransactions(transactions);

        List<Transaction> loadedTransactions = storageService.loadTransactions();
        assertEquals(transactions.size(), loadedTransactions.size());
        assertEquals(transactions.get(0).getAmount(), loadedTransactions.get(0).getAmount());
        assertEquals(transactions.get(1).getDescription(), loadedTransactions.get(1).getDescription());
    }

    @Test
    void testLoadAccountsFileNotExist() {
        List<Account> accounts = storageService.loadAccounts();
        assertTrue(accounts.isEmpty());
    }

    @Test
    void testLoadCategoriesFileNotExist() {
        List<Category> categories = storageService.loadCategories();
        assertTrue(categories.isEmpty());
    }

    @Test
    void testLoadTransactionsFileNotExist() {
        List<Transaction> transactions = storageService.loadTransactions();
        assertTrue(transactions.isEmpty());
    }
}
