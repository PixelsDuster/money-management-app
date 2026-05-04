package Service;

import java.util.stream.Collectors;
import java.util.List;
import java.util.Iterator;

import Model.Category;
import Model.TransactionType;

public class CategoryService {
 
    private static CategoryService service = null;
    private List<Category> categoryList;
    private boolean persistEnabled = true;

    private CategoryService(){
        this.categoryList = StorageService.getInstance().loadCategories();
    }

    public static CategoryService getInstance(){
        if(service == null){
            service = new CategoryService();
        }
        return service;
    }

    public void createCategory(String name, TransactionType type){
        Category category = new Category(name, type);
        this.categoryList.add(category);
        persist();
    }

    public List<Category> getCategoryList(){
        return this.categoryList;
    }

    public Category getCategoryById(String categoryId){
        return this.categoryList.stream()
                    .filter(category -> category.getId().equals(categoryId))
                    .findFirst()
                    .orElse(null);
    }

    public List<Category> getCategoryByType(TransactionType type){
        return this.categoryList.stream()
                    .filter(category -> category.getType() == type)
                    .collect(Collectors.toList());
    }

    public void updateCategoryName(String categoryId, String name){
        this.categoryList.stream()
            .filter(category -> category.getId().equals(categoryId))
            .findFirst()
            .ifPresent(category -> category.setName(name));
        
        persist();
    }

    public void updateCategoryType(String categoryId, TransactionType type){
        this.categoryList.stream()
            .filter(category -> category.getId().equals(categoryId))
            .findFirst()
            .ifPresent(category -> category.setType(type));

        persist();
    }

    public void deleteCategory(String categoryId){
        Iterator<Category> it = this.categoryList.iterator();
        while(it.hasNext()){
            Category currentCategory = it.next();
            if(currentCategory.getId().equals(categoryId)){
                it.remove();
                persist();
                break;
            }
        }
    }

    public void clear(){
        this.categoryList.clear();
        persist();
    }

    public void persist(){
        if(persistEnabled){
            StorageService.getInstance().saveCategories(this.categoryList);
        }
    }

    public void setPersistEnabled(boolean enabled){
        this.persistEnabled = enabled;
    }
}
