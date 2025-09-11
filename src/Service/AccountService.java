package Service;

import java.util.List;
import java.util.Iterator;

import Model.Account;

public class AccountService {
    private static AccountService service = null;
    private List<Account> accountsList;
    private boolean persistEnabled = true;

    private AccountService(){
        this.accountsList = StorageService.getInstance().loadAccounts();
    }

    public static AccountService getInstance(){
        if(service == null){
            service = new AccountService();
        }
        return service;
    }

    public void createAccount(String name, Double balance){
        Account account = new Account(name, balance);
        this.accountsList.add(account);
        persist();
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

        persist();
    }

    public void updateAccountBalance(String accountId, Double balance){
        this.accountsList.stream()
            .filter(account -> account.getId().equals(accountId))
            .findFirst()
            .ifPresent(account -> account.setBalance(balance));

        persist();
    }

    public void transfer(String fromAccountID, String toAccountID, Double amount){
        Account fromAccount = getAccountById(fromAccountID);
        Account toAccount = getAccountById(toAccountID);
        if(fromAccount != null && toAccount != null){
            fromAccount.setBalance(fromAccount.getBalance() - amount);
            toAccount.setBalance(toAccount.getBalance() + amount);
            persist();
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
        
        persist();
    }

    public void deposite(String accountId, Double amount){
        this.accountsList.stream()
            .filter(account -> account.getId().equals(accountId))
            .findFirst()
            .ifPresent(account -> account.setBalance(account.getBalance() + amount));

        persist();
    }

    public void deleteAccount(String accountId){
        Iterator<Account> it = this.accountsList.iterator();
        while(it.hasNext()){
            Account currentAccount = it.next();
            if(currentAccount.getId().equals(accountId)){
                it.remove();
                persist();
                break;
            }
        }
    }

    public void clear(){
        this.accountsList.clear();
        persist();
    }
    
    public void persist(){
        if(persistEnabled){
            StorageService.getInstance().saveAccounts(this.accountsList);
        }
    }

    public void setPersistEnabled(boolean enabled){
        this.persistEnabled = enabled;
    }
}