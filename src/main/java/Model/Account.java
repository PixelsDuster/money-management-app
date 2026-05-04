package Model;

import Util.IdGenerator;

public class Account {

    private String id;
    private String name;
    private Double balance;

    public Account(String name, Double balance){
        this.name = name;
        this.balance = balance;
        this.id = IdGenerator.generateID();
    }

    public String getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Double getBalance(){
        return this.balance;
    }

    public void setBalance(Double balance){
        this.balance = balance;
    }

    @Override
    public String toString(){
        return this.name; 
    }

}
