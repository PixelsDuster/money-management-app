package UI.Components;

import Model.Category;
import Model.TransactionType;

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

public class CategoryDialog extends Dialog<Category> {
    
    private ComboBox<TransactionType> typeBox;
    private TextField nameField;
    private Category category;

    // Edit Mode
    public CategoryDialog(Category category){
        super();
        this.setTitle("Edit Category");
        this.category = category;

        buildUI();
        setResultConverter();
    }

    // Add Mode
    public CategoryDialog(TransactionType type){
        super();
        this.setTitle("Add Category");
        this.category = null;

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
                         (typeBox.getValue() == null));
            }
        });
    }

    public void setResultConverter(){
        setResultConverter(button -> {
            if(button == ButtonType.OK){
                String name = nameField.getText();
                TransactionType type = typeBox.getValue();

                return new Category(
                    name,
                    type
                );
            }
            return null;
        });
    }

    public Pane createGridPane(){
        VBox content = new VBox();
        Label nameLabel = new Label("Name");
        Label typeLabel = new Label("Transaction Type");
        this.nameField = new TextField();
        this.typeBox = new ComboBox<>();
        this.typeBox.getItems().addAll(
            TransactionType.values()
        );

        // Editing mode
        if(this.category != null){
            this.nameField.setText(String.valueOf(this.category.getName()));
            this.typeBox.setValue(
                this.category.getType()
            );
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(nameLabel, 0, 0);
        grid.add(typeLabel, 0, 1);
        grid.add(nameField, 1, 0);
        GridPane.setHgrow(this.nameField, Priority.ALWAYS);
        grid.add(typeBox, 1, 1);
        GridPane.setHgrow(this.typeBox, Priority.ALWAYS);

        content.getChildren().add(grid);
        return content;
    }

}
