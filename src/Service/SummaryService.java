package Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import Model.Category;
import Model.Transaction;
import Model.TransactionType;

public class SummaryService {
    private static SummaryService service = null;

    private final TransactionService transactionService;
    private final CategoryService categoryService;

    private SummaryService() {
        this.transactionService = TransactionService.getInstance();
        this.categoryService = CategoryService.getInstance();
    }

    public static SummaryService getInstance(){
        if(service == null){
            service = new SummaryService();
        }
        return service;
    }

    public double getMonthlyTotal(TransactionType type, int month, int year){
        List<Transaction> transactions = transactionService.getTransactionByType(type);
        return transactions.stream()
                .filter(transaction -> transaction.getDate().getMonthValue() == month 
                                    && transaction.getDate().getYear() == year)
                .mapToDouble(transaction -> transaction.getAmount())
                .sum();
    }

    public double getTotalIncome(){
        List<Transaction> transactions = transactionService.getTransactionByType(TransactionType.INCOME);
        return transactions.stream()
                .mapToDouble(transaction -> transaction.getAmount())
                .sum();
    }

    public double getTotalExpenses(){
        List<Transaction> transactions = transactionService.getTransactionByType(TransactionType.EXPENSE);
        return transactions.stream()
                .mapToDouble(transaction -> transaction.getAmount())
                .sum();
    }

    public double getBalance(){
        return getTotalIncome() - getTotalExpenses();
    }

    public double getTotalAmountByCategory(String categoryId){
        List<Transaction> transactions = transactionService.getTransactionByCategory(categoryId);
        return transactions.stream()
                .mapToDouble(transaction -> transaction.getAmount())
                .sum();
    }

    public List<Transaction> getTransactionsByDateRange(LocalDateTime start, LocalDateTime end){
        List<Transaction> transactions = transactionService.getTransactionList();
        return transactions.stream()
                .filter(transaction -> (transaction.getDate().isEqual(start) || transaction.getDate().isAfter(start)) 
                                    && (transaction.getDate().isEqual(end) || transaction.getDate().isBefore(end)))
                .collect(Collectors.toList());
    }

    public Map<Category, Double> getMonthlySummary(TransactionType type, int month, int year){
        List<Transaction> transactions = transactionService.getTransactionByType(type);
        return transactions.stream()
                .filter(transaction -> transaction.getDate().getMonthValue() == month 
                                    && transaction.getDate().getYear() == year)
                .collect(Collectors.groupingBy(
                    transaction -> categoryService.getCategoryById(transaction.getCategoryId()),
                    Collectors.summingDouble(Transaction::getAmount)
                ));
    }

    public Map<Category, Double> getMonthlyExpenseSummary(int month, int year){
        return getMonthlySummary(TransactionType.EXPENSE, month, year);
    }

    public Map<Category, Double> getMonthlyIncomeSummary(int month, int year){
        return getMonthlySummary(TransactionType.INCOME, month, year);
    }

}
