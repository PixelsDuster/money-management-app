package UI.Components;

import Model.Account;
import Service.AccountService;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TransferDialog extends Dialog<Void> {
    
    private ComboBox<Account> fromBox;
    private ComboBox<Account> toBox;
    private TextField amountField;

    public TransferDialog(){
        setTitle("Transfer Money");

        buildUI();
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
                return !((amountField.getText().isEmpty()) ||
                         (fromBox.getValue() == null)  ||
                         (toBox.getValue() == null));
            }
        });
    }

    public Pane createGridPane(){
        VBox content = new VBox();
        Label amountLabel = new Label("Amount");
        Label fromAccountLabel = new Label("From Account");
        Label toAccountLabel = new Label("To Account");
        this.amountField = new TextField();
        this.fromBox = new ComboBox<>();
        this.fromBox.getItems().addAll(
            AccountService.getInstance().getAccountList()
        );
        this.toBox = new ComboBox<>();
        this.toBox.getItems().addAll(
            AccountService.getInstance().getAccountList()
        );

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(fromAccountLabel, 0, 0);
        grid.add(toAccountLabel, 0, 1);
        grid.add(amountLabel, 0, 2);
        grid.add(fromBox, 1, 0);
        GridPane.setHgrow(this.fromBox, Priority.ALWAYS);
        grid.add(toBox, 1, 1);
        GridPane.setHgrow(this.toBox, Priority.ALWAYS);
        grid.add(amountField, 1, 2);
        GridPane.setHgrow(this.amountField, Priority.ALWAYS);

        content.getChildren().add(grid);
        return content;
    }

    public String getFromAccountId(){
        return fromBox.getValue().getId();
    }

    public String getToAccountId(){
        return toBox.getValue().getId();
    }

    public Double getAmount(){
        return Double.parseDouble(amountField.getText());
    }

}
