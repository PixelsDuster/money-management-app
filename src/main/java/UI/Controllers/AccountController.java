package UI.Controllers;

import java.util.List;
import java.util.Optional;

import Model.Account;
import Service.AccountService;
import UI.Components.AccountDialog;
import UI.Components.TransferDialog;
import UI.Views.AccountView;
import javafx.scene.control.Dialog;

public class AccountController {
    
    private final AccountService accountService;
    private final AccountView accountView;

    public AccountController(AccountView accountView){
        this.accountService = AccountService.getInstance();
        this.accountView = accountView;

        initController();
        loadAccounts();
    }

    private void initController(){
        accountView.getTransferButton().setOnAction(event -> transferAmount());
        accountView.getAddButton().setOnAction(event -> addAccount());
        accountView.getDeleteButton().setOnAction(event -> deleteAccount());
        accountView.getEditButton().setOnAction(event -> editAccount());
    }

    private void loadAccounts(){
        List<Account> accounts = this.accountService.getAccountList();
        this.accountView.setAccounts(accounts);
    }

    public void addAccount(){
        Dialog<Account> accountDialog = new AccountDialog();
        Optional<Account> result = accountDialog.showAndWait();
        if(result.isPresent()){
            this.accountService.createAccount(result.get().getName(), result.get().getBalance());
        }

        loadAccounts();
    }

    public void deleteAccount(){
        Account selected = this.accountView.getAccounts().getSelectionModel().getSelectedItem();
        if(selected != null){
            this.accountService.deleteAccount(selected.getId());

            loadAccounts();
        }
    }

    public void editAccount(){
        Account selected = this.accountView.getAccounts().getSelectionModel().getSelectedItem();
        if(selected != null){
            Dialog<Account> dialog = new AccountDialog(selected);
            Optional<Account> result = dialog.showAndWait();
            result.ifPresent(updated -> {
                this.accountService.updateAccountBalance(selected.getId(), updated.getBalance());
                this.accountService.updateAccountName(selected.getId(), updated.getName());

                loadAccounts();
            });
        }
    }

    public void transferAmount(){
        TransferDialog dialog = new TransferDialog();
        Optional<Void> result = dialog.showAndWait();
        if(result.isPresent()){
            this.accountService.transfer(
                dialog.getFromAccountId(), 
                dialog.getToAccountId(), 
                dialog.getAmount()
            );
        }

        loadAccounts();
    }

}
