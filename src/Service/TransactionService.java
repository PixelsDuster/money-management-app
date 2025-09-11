package Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Iterator;

import Model.Transaction;
import Model.TransactionType;

public class TransactionService {
    
    private static TransactionService service = null;
    private List<Transaction> transactionList;
    private boolean persistEnabled = true;
    
    private TransactionService(){
        this.transactionList = StorageService.getInstance().loadTransactions();
    }

    public static TransactionService getInstance(){
        if(service == null){
            service = new TransactionService();
        }
        return service;
    }

    public void createTransaction(TransactionType type, Double amount, String categoryId, String accountId, String description){
        if(amount == null || amount <= 0){
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        if(AccountService.getInstance().getAccountById(accountId) == null){
            throw new IllegalArgumentException("Invalid AccountID: " + accountId);
        }

        if(CategoryService.getInstance().getCategoryById(categoryId) == null){
            throw new IllegalArgumentException("Invalid CategoryID: " + categoryId);
        }

        Transaction transaction = new Transaction(type, amount, categoryId, accountId, description);
        this.transactionList.add(transaction);
        persist();
    }

    public List<Transaction> getTransactionList(){
        return this.transactionList;
    }

    public Transaction getTransactionById(String transactionId){
        return this.transactionList.stream()
                    .filter(transaction -> transaction.getId().equals(transactionId))
                    .findFirst()
                    .orElse(null);
    }

    public List<Transaction> getTransactionByAccount(String accountId){
        return this.transactionList.stream()
                    .filter(transaction -> transaction.getAccountId().equals(accountId))
                    .collect(Collectors.toList());
    }

    public List<Transaction> getTransactionByCategory(String categoryId){
        return this.transactionList.stream()
                    .filter(transaction -> transaction.getCategoryId().equals(categoryId))
                    .collect(Collectors.toList());
    }

    public List<Transaction> getTransactionByType(TransactionType type){
        return this.transactionList.stream()
                    .filter(transaction -> transaction.getType() == type)
                    .collect(Collectors.toList());
    }

    public void updateTransactionAmount(String transactionId, Double amount){
        if(amount == null || amount <= 0){
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        this.transactionList.stream()
            .filter(transaction -> transaction.getId().equals(transactionId))
            .findFirst()
            .ifPresent(transaction -> transaction.setAmount(amount));

        persist();
    }

    public void updateTransactionDescription(String transactionId, String description){
        this.transactionList.stream()
            .filter(transaction -> transaction.getId().equals(transactionId))
            .findFirst()
            .ifPresent(transaction -> transaction.setDescription(description));

        persist();
    }

    public void updateTransactionCategory(String transactionId, String categoryId){
        if(CategoryService.getInstance().getCategoryById(categoryId) == null){
            throw new IllegalArgumentException("Invalid CategoryID: " + categoryId);
        }

        this.transactionList.stream()
            .filter(transaction -> transaction.getId().equals(transactionId))
            .findFirst()
            .ifPresent(transaction -> transaction.setCategoryId(categoryId));

        persist();
    }

    public void updateTransactionAccount(String transactionId, String accountId){
        if(AccountService.getInstance().getAccountById(accountId) == null){
            throw new IllegalArgumentException("Invalid AccountID: " + accountId);
        }

        this.transactionList.stream()
            .filter(transaction -> transaction.getId().equals(transactionId))
            .findFirst()
            .ifPresent(transaction -> transaction.setAccountId(accountId));

        persist();
    }

    public void deleteTransaction(String transactionId){
        Iterator<Transaction> it = this.transactionList.iterator();
        while(it.hasNext()){
            Transaction currentTransaction = it.next();
            if(currentTransaction.getId().equals(transactionId)){
                it.remove();
                persist();
                break;
            }
        }
    }

    public void clear(){
        this.transactionList.clear();
        persist();
    }

    public void persist(){
        if(persistEnabled){
            StorageService.getInstance().saveTransactions(transactionList);
        }
    }

    public void setPersistEnabled(boolean enabled){
        this.persistEnabled = enabled;
    }

}
