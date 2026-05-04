package UI.Controllers;

import java.util.List;
import java.util.Optional;

import Model.Transaction;
import Model.TransactionType;
import Service.TransactionService;
import UI.Components.TransactionDialog;
import UI.Views.TransactionView;
import javafx.scene.control.Dialog;

public class TransactionController {
    
    private final TransactionService transactionService;
    private final TransactionView transactionView;
    private TransactionType currentType;

    public TransactionController(TransactionView transactionView){
        this.transactionView = transactionView;
        this.transactionService = TransactionService.getInstance();
        this.currentType = TransactionType.EXPENSE;

        initController();
        loadTransactions();
    }

    private void initController(){
        transactionView.getSwitchButton().setOnAction(event -> switchTable());
        transactionView.getAddButton().setOnAction(event -> addTransaction());
        transactionView.getDeleteButton().setOnAction(event -> deleteTransaction());
        transactionView.getEditButton().setOnAction(event -> editTransaction());
    }

    private void loadTransactions(){
        List<Transaction> transactions = this.transactionService.getTransactionByType(this.currentType);
        this.transactionView.setTransactions(transactions);
    }

    private void switchTable(){
        this.currentType = (currentType == TransactionType.EXPENSE) 
            ? TransactionType.INCOME
            : TransactionType.EXPENSE;
        
        this.transactionView.getSwitchButton().setText(
            currentType == TransactionType.EXPENSE ? "Income" : "Expense"
        );
        this.transactionView.switchLabel(currentType == TransactionType.EXPENSE ? "Expense" : "Income");

        loadTransactions();
    }

    private void addTransaction(){
        Dialog<Transaction> transactionDialog = new TransactionDialog(this.currentType);
        Optional<Transaction> result = transactionDialog.showAndWait();
        if(result.isPresent()){
            this.transactionService.createTransaction(currentType, result.get().getAmount(), result.get().getCategoryId(), result.get().getAccountId(), result.get().getDescription());
        }

        loadTransactions();
    }

    private void deleteTransaction(){
        Transaction selected = this.transactionView.getTransactions().getSelectionModel().getSelectedItem();
        if(selected != null){
            this.transactionService.deleteTransaction(selected.getId());
            
            loadTransactions();
        }
    }

    private void editTransaction(){
        Transaction selected = this.transactionView.getTransactions().getSelectionModel().getSelectedItem();
        if(selected != null){
            TransactionDialog dialog = new TransactionDialog(selected);
            Optional<Transaction> result = dialog.showAndWait();
            result.ifPresent(updated -> {
                transactionService.updateTransactionAmount(selected.getId(), updated.getAmount());
                transactionService.updateTransactionDescription(selected.getId(), updated.getDescription());
                transactionService.updateTransactionCategory(selected.getId(), updated.getCategoryId());
                transactionService.updateTransactionAccount(selected.getId(), updated.getAccountId());
                
                loadTransactions(); 
        });
        }
    }

}
