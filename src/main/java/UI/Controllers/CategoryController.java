package UI.Controllers;

import Model.Category;
import Model.TransactionType;
import Service.CategoryService;
import UI.Views.CategoryView;
import UI.Components.CategoryDialog;

import java.util.List;
import java.util.Optional;
import javafx.scene.control.Dialog;

public class CategoryController {
    
    private final CategoryService categoryService;
    private final CategoryView categoryView;
    private TransactionType currentType;

    public CategoryController(CategoryView categoryView){
        this.categoryView = categoryView;
        this.categoryService = CategoryService.getInstance();
        this.currentType = TransactionType.EXPENSE;

        initController();
        loadCategories();
    }

    private void initController(){
        categoryView.getSwitchButton().setOnAction(event -> switchTable());
        categoryView.getAddButton().setOnAction(event -> addCategory());
        categoryView.getDeleteButton().setOnAction(event -> deleteCategory());
        categoryView.getEditButton().setOnAction(event -> editCategory());
    }

    private void loadCategories(){
        List<Category> categories = this.categoryService.getCategoryByType(currentType);
        this.categoryView.setCategories(categories);
    }

    private void switchTable(){
        this.currentType = (currentType == TransactionType.EXPENSE) 
            ? TransactionType.INCOME
            : TransactionType.EXPENSE;
        
        this.categoryView.getSwitchButton().setText(
            currentType == TransactionType.EXPENSE ? "Income" : "Expense"
        );    
        this.categoryView.switchLabel(currentType == TransactionType.EXPENSE ? "Expense Categories" : "Income Categories");
        
        loadCategories();
    }

    private void addCategory(){
        Dialog<Category> categoryDialog = new CategoryDialog();
        Optional<Category> result = categoryDialog.showAndWait();
        if(result.isPresent()){
            this.categoryService.createCategory(result.get().getName(), result.get().getType());
        }

        loadCategories();
    }

    private void deleteCategory(){
        Category selected = this.categoryView.getCategories().getSelectionModel().getSelectedItem();
        if(selected != null){
            this.categoryService.deleteCategory(selected.getId());

            loadCategories();
        }
    }

    private void editCategory(){
        Category selected = this.categoryView.getCategories().getSelectionModel().getSelectedItem();
        if(selected != null){
            Dialog<Category> dialog = new CategoryDialog(selected);
            Optional<Category> result = dialog.showAndWait();
            result.ifPresent(updated -> {
                this.categoryService.updateCategoryName(selected.getId(), updated.getName());
                this.categoryService.updateCategoryType(selected.getId(), updated.getType());

                loadCategories();
            });
        }
    }

}
