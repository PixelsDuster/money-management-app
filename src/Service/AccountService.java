package Service;

import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;

import Model.Account;

public class AccountService {
    private static AccountService service = null;
    private List<Account> accountsList;

    private AccountService(){
        this.accountsList = new LinkedList<>();
    }

    public static AccountService getInstance(){
        if(service == null){
            service = new AccountService();
        }
        return service;
    }

    public void createAccount(String name, Double balance){
        this.accountsList.add(new Account(name, balance));
    }

    public List<Account> getAccountList(){
        return this.accountsList;
    }

    public Account getAccountById(String accountId){
        return this.accountsList.stream()
                    .filter(account -> account.getId().equals(accountId))
                    .findFirst()
                    .orElse(null);

    }

    public void updateAccountName(String accountId, String name){
        this.accountsList.stream()
            .filter(account -> account.getId().equals(accountId))
            .findFirst()
            .ifPresent(account -> account.setName(name));
    }

    public void updatesAccountBalance(String accountId, Double balance){
        this.accountsList.stream()
            .filter(account -> account.getId().equals(accountId))
            .findFirst()
            .ifPresent(account -> account.setBalance(balance));

    }

    public void transfer(String fromAccountID, String toAccountID, Double amount){
        Account fromAccount = getAccountById(fromAccountID);
        Account toAccount = getAccountById(toAccountID);
        if(fromAccount != null && toAccount != null){
            fromAccount.setBalance(fromAccount.getBalance() - amount);
            toAccount.setBalance(toAccount.getBalance() + amount);
        }
    }

    public Double totalBalance(){
        Double sum = this.accountsList.stream()
                        .mapToDouble(account -> account.getBalance())
                        .sum();
        return sum;
    }

    public void withdraw(String accountId, Double amount){
        this.accountsList.stream()
            .filter(account -> account.getId().equals(accountId))
            .findFirst()
            .ifPresent(account -> account.setBalance(account.getBalance() - amount));
    }

    public void deposite(String accountId, Double amount){
        this.accountsList.stream()
            .filter(account -> account.getId().equals(accountId))
            .findFirst()
            .ifPresent(account -> account.setBalance(account.getBalance() + amount));
    }

    public void deleteAccount(String accountId){
        Iterator<Account> it = this.accountsList.iterator();
        while(it.hasNext()){
            Account currentAccount = it.next();
            if(currentAccount.getId().equals(accountId)){
                it.remove();
                break;
            }
        }
    }

    public void clear(){
        this.accountsList.clear();
    }
    
}