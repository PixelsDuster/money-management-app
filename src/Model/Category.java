package Model;

import Util.IdGenerator;

public class Category {
    
    private String id;
    private String name;
    private TransactionType type;

    public Category(String name, TransactionType type){
        this.id = IdGenerator.generateID();
        this.name = name;
        this.type = type;
    }

    public String getId(){
        return this.id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setType(TransactionType type){
        this.type = type;
    }

    public TransactionType getType(){
        return this.type;
    }

    @Override
    public String toString(){
        return this.name; 
    }
}
