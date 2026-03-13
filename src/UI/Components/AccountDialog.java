package UI.Components;

import Model.Account;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AccountDialog extends Dialog<Account> {
    
    private TextField nameField;
    private TextField balanceField;
    private Account account;

    // Edit mode
    public AccountDialog(Account account){
        super();
        this.setTitle("Edit Account");
        this.account = account;

        buildUI();
        setResultConverter();
    }

    // Add mode
    public AccountDialog(){
        super();
        this.setTitle("Add Account");
        this.account = null;

        buildUI();
        setResultConverter();
    }

    private void buildUI(){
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
                return !((nameField.getText().isEmpty()) ||
                         (balanceField.getText().isEmpty()));
            }
        });
    }

    private void setResultConverter(){
        setResultConverter(button -> {
            if(button == ButtonType.OK){
                String name = nameField.getText();
                Double balance = Double.parseDouble(balanceField.getText());

                return new Account(
                    name,
                    balance
                );
            }
            return null;
        });
    }

    public Pane createGridPane(){
        VBox content = new VBox();
        Label nameLabel = new Label("Name");
        Label balanceLabel = new Label("Balance");
        this.nameField = new TextField();
        this.balanceField = new TextField();
        
        // Editing mode
        if(this.account != null){
            this.nameField.setText(this.account.getName());
            this.balanceField.setText(String.valueOf(this.account.getBalance()));
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(nameLabel, 0, 0);
        grid.add(balanceLabel, 0, 1);
        grid.add(nameField, 1, 0);
        GridPane.setHgrow(this.nameField, Priority.ALWAYS);
        grid.add(balanceField, 1, 1);
        GridPane.setHgrow(this.balanceField, Priority.ALWAYS);

        content.getChildren().add(grid);
        return content;
    }

}
