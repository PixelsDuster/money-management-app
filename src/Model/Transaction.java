package Model;

import java.time.LocalDateTime;

import Util.IdGenerator;

public class Transaction {
    
    private String id;
    private TransactionType type;
    private Double amount;
    private LocalDateTime date;
    private String categoryId;
    private String accountId;
    private String description;

    public Transaction(TransactionType type, Double amount, String categoryId, String accountId, String description){
        this(type, amount, LocalDateTime.now(), categoryId, accountId, description);
    }
    
    public Transaction(TransactionType type, Double amount, LocalDateTime date, String categoryId, String accountId, String description){
        this.id = IdGenerator.generateID();
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.categoryId = categoryId;
        this.accountId = accountId;
        this.description = description;
    }

    public String getId(){
        return this.id;
    }

    public TransactionType getType(){
        return this.type;
    }

    public Double getAmount(){
        return this.amount;
    }

    public void setAmount(Double amount){
        this.amount = amount;
    }

    public LocalDateTime getDate(){
        return this.date;
    }

    public String getCategoryId(){
        return this.categoryId;
    }

    public void setCategoryId(String categoryId){
        this.categoryId = categoryId;
    }

    public String getAccountId(){
        return this.accountId;
    }

    public void setAccountId(String accountId){
        this.accountId = accountId;
    }

    public String getDescription(){
        return this.description;
    }

    public void setDescription(String description){
        this.description = description;
    }
}
