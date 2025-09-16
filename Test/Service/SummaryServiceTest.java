package Service;

import Model.Transaction;
import Model.TransactionType;
import Model.Category;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SummaryServiceTest {

    private SummaryService summaryService;
    private TransactionService transactionService;
    private CategoryService categoryService;
    private AccountService accountService;

    private String categoryExpenseId;
    private String categoryIncomeId;
    private String accountId;

    @BeforeAll
    void initAll() {
        accountService = AccountService.getInstance();
        accountService.setPersistEnabled(false);
        accountService.createAccount("MainAccount", 1000.0);
        accountId = accountService.getAccountList().get(0).getId();

        categoryService = CategoryService.getInstance();
        categoryService.setPersistEnabled(false);
        categoryService.createCategory("Groceries", TransactionType.EXPENSE);
        categoryService.createCategory("Salary", TransactionType.INCOME);

        categoryExpenseId = categoryService.getCategoryList().stream()
                .filter(c -> c.getType() == TransactionType.EXPENSE)
                .findFirst().get().getId();
        categoryIncomeId = categoryService.getCategoryList().stream()
                .filter(c -> c.getType() == TransactionType.INCOME)
                .findFirst().get().getId();
    }

    @BeforeEach
    void init() {
        transactionService = TransactionService.getInstance();
        transactionService.setPersistEnabled(false);
        transactionService.clear();

        summaryService = SummaryService.getInstance();

        // Create initial transactions
        transactionService.createTransaction(TransactionType.EXPENSE, 50.0, categoryExpenseId, accountId, "Groceries");
        transactionService.createTransaction(TransactionType.INCOME, 500.0, categoryIncomeId, accountId, "Salary");
    }

    @Test
    void testTotalIncome() {
        double totalIncome = summaryService.getTotalIncome();
        assertEquals(500.0, totalIncome);
    }

    @Test
    void testTotalExpenses() {
        double totalExpenses = summaryService.getTotalExpenses();
        assertEquals(50.0, totalExpenses);
    }

    @Test
    void testBalance() {
        double balance = summaryService.getBalance();
        assertEquals(450.0, balance);
    }

    @Test
    void testTotalAmountByCategory() {
        double expenseTotal = summaryService.getTotalAmountByCategory(categoryExpenseId);
        double incomeTotal = summaryService.getTotalAmountByCategory(categoryIncomeId);

        assertEquals(50.0, expenseTotal);
        assertEquals(500.0, incomeTotal);
    }

    @Test
    void testTransactionsByDateRange() {
        LocalDateTime start = LocalDateTime.now().minusDays(1);
        LocalDateTime end = LocalDateTime.now().plusDays(1);

        List<Transaction> transactions = summaryService.getTransactionsByDateRange(start, end);
        assertEquals(2, transactions.size());
    }

    @Test
    void testMonthlyExpenseSummary() {
        int month = LocalDateTime.now().getMonthValue();
        int year = LocalDateTime.now().getYear();

        Map<Category, Double> expenseSummary = summaryService.getMonthlyExpenseSummary(month, year);
        assertTrue(expenseSummary.containsKey(categoryService.getCategoryById(categoryExpenseId)));
        assertEquals(50.0, expenseSummary.get(categoryService.getCategoryById(categoryExpenseId)));
    }

    @Test
    void testMonthlyIncomeSummary() {
        int month = LocalDateTime.now().getMonthValue();
        int year = LocalDateTime.now().getYear();

        Map<Category, Double> incomeSummary = summaryService.getMonthlyIncomeSummary(month, year);
        assertTrue(incomeSummary.containsKey(categoryService.getCategoryById(categoryIncomeId)));
        assertEquals(500.0, incomeSummary.get(categoryService.getCategoryById(categoryIncomeId)));
    }

}
