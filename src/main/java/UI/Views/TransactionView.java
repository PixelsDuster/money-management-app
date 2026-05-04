package UI.Views;

import java.util.List;

import Model.Transaction;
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

public class TransactionView extends VBox{
    
    private Label title;
    private Button addButton;
    private Button editButton;
    private Button deleteButton;
    private Button switchButton;
    private TableView<Transaction> transactions;

    public TransactionView(){
        
        setFillWidth(true);
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20, 20, 20, 20));
        getStyleClass().add("main-container");

        // Creating the Title
        this.title = new Label("Expenses");
        this.title.getStyleClass().add("view-title");
        HBox titleWrapper = new HBox(title);
        titleWrapper.setAlignment(Pos.TOP_CENTER);
        titleWrapper.setMaxWidth(Double.MAX_VALUE);

        // Creating the Buttons
        this.deleteButton = new Button("Delete");
        this.editButton = new Button("Edit");
        this.switchButton = new Button("Income");
        this.addButton = new Button("Add");
        HBox buttons = new HBox(20, switchButton, editButton, deleteButton, addButton);
        buttons.setAlignment(Pos.CENTER);
        buttons.setMaxWidth(Double.MAX_VALUE);

        // Creating the Transactions list
        this.transactions = new TableView<>();
        this.transactions.setPrefHeight(300);
        this.transactions.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        TableColumn<Transaction, Double> amountCol = new TableColumn<>("Amount");
        TableColumn<Transaction, String> dateCol = new TableColumn<>("Date");
        TableColumn<Transaction, String> descriptionCol = new TableColumn<>("Description");
        TableColumn<Transaction, String> accountCol = new TableColumn<>("Account");
        TableColumn<Transaction, String> categoryCol = new TableColumn<>("Category");
        this.transactions.getColumns().addAll(amountCol, dateCol, accountCol, categoryCol, descriptionCol);
        amountCol.setCellValueFactory(
            data -> new SimpleDoubleProperty(data.getValue().getAmount()).asObject()
        );
        dateCol.setCellValueFactory(
            data -> new SimpleStringProperty(String.valueOf(data.getValue().getDate()))
        );
        descriptionCol.setCellValueFactory(
            data -> new SimpleStringProperty(String.valueOf(data.getValue().getDescription()))
        );
        accountCol.setCellValueFactory(
            data -> new SimpleStringProperty(String.valueOf(data.getValue().getAccountName()))
        );
        categoryCol.setCellValueFactory(
            data -> new SimpleStringProperty(String.valueOf(data.getValue().getCategoryName()))
        );

        //Filling the layout
        getChildren().addAll(titleWrapper, transactions, buttons);

    }

    public Button getSwitchButton(){ return this.switchButton; }
    public Button getEditButton(){ return this.editButton; }
    public Button getAddButton(){ return this.addButton; }
    public Button getDeleteButton(){ return this.deleteButton; }

    public void setTransactions(List<Transaction> transactions){
        this.transactions.getItems().setAll(transactions);
    }

    public void switchLabel(String title){
        this.title.setText(title);
    }

    public TableView<Transaction> getTransactions(){
        return this.transactions;
    }

}
