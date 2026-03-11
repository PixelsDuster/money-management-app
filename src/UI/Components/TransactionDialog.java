package UI.Components;

import Model.Account;
import Model.Transaction;
import Model.TransactionType;
import Service.AccountService;
import Service.CategoryService;
import Model.Category;

import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class TransactionDialog extends Dialog<Transaction> {
    
    private TextField amountField;
    private ComboBox<Category> categoryBox;
    private ComboBox<Account> accountBox;
    private TextField descriptionField;
    private TransactionType currentType;
    private Transaction transaction;
    
    // Edit mode
    public TransactionDialog(Transaction transaction){
        super();
        this.setTitle("Edit Transaction");
        this.transaction = transaction;
        this.currentType = transaction.getType();

        buildUI();
        setResultConverter();
    }

    // Add mode
    public TransactionDialog(TransactionType currentType){
        super();
        this.setTitle("Add Transaction");
        this.transaction = null;
        this.currentType = currentType;

        buildUI();
        setResultConverter();
    }

    private void buildUI() {
        Pane pane = createGridPane();
        getDialogPane().setContent(pane);

        getDialogPane().getStylesheets().add(
            getClass().getResource("/Resources/style.css").toExternalForm()
        );

        Stage stage = (Stage) getDialogPane().getScene().getWindow();
        stage.getIcons().add(new Image(
            getClass().getResourceAsStream("/Resources/icon.png")
        ));

        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        Button button = (Button) getDialogPane().lookupButton(ButtonType.OK);
        button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                if(!validDialog()){
                    event.consume();
                }
            }
            private boolean validDialog(){
                return !((amountField.getText().isEmpty()) ||
                         (categoryBox.getValue() == null)  ||
                         (accountBox.getValue() == null));
            }
        });

    }
    
    private void setResultConverter() {
        setResultConverter(button -> {
            if(button == ButtonType.OK){
                double amount = Double.parseDouble(amountField.getText());
                Category category = categoryBox.getValue();
                Account account = accountBox.getValue();
                String description = descriptionField.getText();

                return new Transaction(
                    currentType,
                    amount,
                    category.getId(),
                    account.getId(),
                    description
                );
            }
            return null;
        });
    }

    public Pane createGridPane(){
        VBox content = new VBox();
        Label amountLabel = new Label("Amount");
        Label accountLabel = new Label("Account");
        Label categoryLabel = new Label("Category");
        Label descriptionLabel = new Label("Description");
        this.amountField = new TextField();
        this.descriptionField = new TextField();
        this.accountBox = new ComboBox<>();
        this.accountBox.getItems().addAll(
            AccountService.getInstance().getAccountList()
        );
        this.categoryBox = new ComboBox<>();
        this.categoryBox.getItems().addAll(
            CategoryService.getInstance().getCategoryByType(this.currentType)
        );

        // Editing mode
        if(this.transaction != null){
            this.amountField.setText(String.valueOf(this.transaction.getAmount()));
            this.descriptionField.setText(this.transaction.getDescription());
            this.accountBox.setValue(
                AccountService.getInstance().getAccountById(transaction.getAccountId())
            );
            this.categoryBox.setValue(
                CategoryService.getInstance().getCategoryById(transaction.getCategoryId())
            );
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(amountLabel, 0, 0);
        grid.add(accountLabel, 0, 1);
        grid.add(categoryLabel, 0, 2);
        grid.add(descriptionLabel, 0, 3);
        grid.add(amountField, 1, 0);
        GridPane.setHgrow(this.amountField, Priority.ALWAYS);
        grid.add(accountBox, 1, 1);
        GridPane.setHgrow(this.accountBox, Priority.ALWAYS);
        grid.add(categoryBox, 1, 2);
        GridPane.setHgrow(this.categoryBox, Priority.ALWAYS);
        grid.add(descriptionField, 1, 3);
        GridPane.setHgrow(this.descriptionField, Priority.ALWAYS);

        content.getChildren().add(grid);
        return content;
    }

}
