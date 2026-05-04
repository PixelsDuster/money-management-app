package UI.Views;

import java.util.List;

import Model.Account;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AccountView extends VBox {
    
    private Button editButton;
    private Button transferButton;
    private Button addButton;
    private Button deleteButton;
    private TableView<Account> accounts;

    public AccountView(){
        setFillWidth(true);
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20, 20, 20, 20));
        getStyleClass().add("main-container");

        // Create the title
        Label title = new Label("Accounts");
        title.getStyleClass().add("view-title");
        HBox titleWrapper = new HBox(title);
        titleWrapper.setAlignment(Pos.TOP_CENTER);
        titleWrapper.setMaxWidth(Double.MAX_VALUE);

        // Creating buttons
        this.deleteButton = new Button("Delete");
        this.editButton = new Button("Edit");
        this.transferButton = new Button("Transfer");
        this.addButton = new Button("Add");
        HBox buttons = new HBox(19, transferButton, editButton, deleteButton, addButton);
        buttons.setAlignment(Pos.CENTER);
        buttons.setMaxWidth(Double.MAX_VALUE);

        // Creating the Accounts list
        this.accounts = new TableView<>();
        this.accounts.setPrefHeight(300);
        this.accounts.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        TableColumn<Account, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(
            data -> new SimpleStringProperty(String.valueOf(data.getValue().getName()))
        );
        TableColumn<Account, Double> balanceCol = new TableColumn<>("Balance");
        balanceCol.setCellValueFactory(
            data -> new SimpleDoubleProperty(data.getValue().getBalance()).asObject()
        );
        this.accounts.getColumns().addAll(nameCol, balanceCol);

        //Filling the layout
        getChildren().addAll(titleWrapper, accounts, buttons);
    }

    public Button getTransferButton(){ return this.transferButton; }
    public Button getEditButton(){ return this.editButton; }
    public Button getAddButton(){ return this.addButton; }
    public Button getDeleteButton(){ return this.deleteButton; }

    public TableView<Account> getAccounts(){
        return this.accounts;
    }

    public void setAccounts(List<Account> accounts){
        this.accounts.getItems().setAll(accounts);
    }
}
