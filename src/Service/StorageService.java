package Service;

import java.util.List;
import java.util.ArrayList;

import java.io.IOException;
import java.io.File;
import java.io.FileReader;
import java.io.Writer;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import Model.Account;
import Model.Category;
import Model.Transaction;

public class StorageService {
    private static StorageService service = null;
    
    private Gson gson;
    private String accountsPath = "Data/accounts.json";
    private String categoriesPath = "Data/categories.json";
    private String transactionsPath = "Data/transactions.json";

    private StorageService() {
        gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new com.google.gson.JsonSerializer<LocalDateTime>() {
                @Override
                public com.google.gson.JsonElement serialize(LocalDateTime src, java.lang.reflect.Type typeOfSrc,
                                                             com.google.gson.JsonSerializationContext context) {
                    return new com.google.gson.JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
                }
            })
            .registerTypeAdapter(LocalDateTime.class, new com.google.gson.JsonDeserializer<LocalDateTime>() {
                @Override
                public LocalDateTime deserialize(com.google.gson.JsonElement json, java.lang.reflect.Type typeOfT,
                                                 com.google.gson.JsonDeserializationContext context) {
                    return LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                }
            })
            .create();
    }

    public static StorageService getInstance(){
        if(service == null){
            service = new StorageService();
        }
        return service;
    }


    public void setAccountsPath(String path){ this.accountsPath = path; }
    public void setCategoriesPath(String path){ this.categoriesPath = path; }
    public void setTransactionsPath(String path){ this.transactionsPath = path; }


    public void saveAccounts(List<Account> accounts) {
        try {
            final Gson gson = this.gson;
            try(Writer writer = new FileWriter(accountsPath)){
                gson.toJson(accounts, writer);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Account> loadAccounts() {
        try {
            final Gson gson = this.gson;
            File file = new File(accountsPath);
            if (!file.exists()){
                return new ArrayList<>();
            }
            try (FileReader reader = new FileReader(file)) {
                Type listType = new TypeToken<List<Account>>(){}.getType();
                List<Account> accounts = gson.fromJson(reader, listType);
                return accounts != null ? accounts : new ArrayList<>();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void saveCategories(List<Category> categories) {
        try {
            final Gson gson = this.gson;
            try(Writer writer = new FileWriter(categoriesPath)){
                gson.toJson(categories, writer);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Category> loadCategories() {
        try {
            final Gson gson = this.gson;
            File file = new File(categoriesPath);
            if (!file.exists()){
                return new ArrayList<>();
            }
            try (FileReader reader = new FileReader(file)) {
                Type listType = new TypeToken<List<Category>>(){}.getType();
                List<Category> categories = gson.fromJson(reader, listType);
                return categories != null ? categories : new ArrayList<>();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void saveTransactions(List<Transaction> transactions) {
        try {
            final Gson gson = this.gson;
            try(Writer writer = new FileWriter(transactionsPath)){
                gson.toJson(transactions, writer);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Transaction> loadTransactions() {
        try {
            final Gson gson = this.gson;
            File file = new File(transactionsPath);
            if (!file.exists()){
                return new ArrayList<>();
            }
            try (FileReader reader = new FileReader(file)) {
                Type listType = new TypeToken<List<Transaction>>(){}.getType();
                List<Transaction> transactions = gson.fromJson(reader, listType);
                return transactions != null ? transactions : new ArrayList<>();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }   
    }

    // These two methods, are for Saving/Exporting all the data into a single big backup file.
    // DO IT LATER, once everythings functions properly
    public void exportJSON(){
        
    }

    public void importJSON(){

    }
}
