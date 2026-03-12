package UI.Views;

import java.util.List;

import Model.Category;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CategoryView extends VBox {
    
    private Button editButton;
    private Button switchButton;
    private Button addButton;
    private Button deleteButton;
    private Label title;
    private TableView<Category> categories;

    public CategoryView(){
        setFillWidth(true);
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20, 20, 20, 20));
        getStyleClass().add("main-container");

        // Create the title
        this.title = new Label("Expense Categories");
        this.title.getStyleClass().add("view-title");
        HBox titleWrapper = new HBox(title);
        titleWrapper.setAlignment(Pos.TOP_CENTER);
        titleWrapper.setMaxWidth(Double.MAX_VALUE);

        // Creating buttons
        this.deleteButton = new Button("Delete");
        this.editButton = new Button("Edit");
        this.switchButton = new Button("Income");
        this.addButton = new Button("Add");
        HBox buttons = new HBox(20, switchButton, editButton, deleteButton, addButton);
        buttons.setAlignment(Pos.CENTER);
        buttons.setMaxWidth(Double.MAX_VALUE);

        // Creating the Categories List
        this.categories = new TableView<>();
        this.categories.setPrefHeight(300);
        this.categories.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        TableColumn<Category, String> nameCol = new TableColumn<>("Name");
        nameCol.setMaxWidth(Double.MAX_VALUE);
        nameCol.setCellValueFactory(
            data -> new SimpleStringProperty(String.valueOf(data.getValue().getName()))
        );
        this.categories.getColumns().add(nameCol);

        // Filling the layout
        getChildren().addAll(titleWrapper, categories, buttons);
    }

    public Button getSwitchButton(){ return this.switchButton; }
    public Button getEditButton(){ return this.editButton; }
    public Button getAddButton(){ return this.addButton; }
    public Button getDeleteButton(){ return this.deleteButton; }

    public void setCategories(List<Category> categories){
        this.categories.getItems().setAll(categories);
    }

    public TableView<Category> getCategories(){
        return this.categories;
    }

    public void switchLabel(String title){
        this.title.setText(title);
    }

}
