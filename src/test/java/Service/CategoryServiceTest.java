package Service;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import Model.Category;
import Model.TransactionType;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CategoryServiceTest {
    CategoryService service;
    List<Category> categoryList;

    @BeforeEach
    void init(){
        service = CategoryService.getInstance();
        service.setPersistEnabled(false);
        service.clear();
        service.createCategory("Groceries", TransactionType.EXPENSE);
        categoryList = service.getCategoryList();
    }

    @Test
    void categoryCreationTest_1(){
        assertEquals(1, categoryList.size());
        assertNotNull(categoryList.get(0).getId());
    }
    
    @Test
    void categoryCreationTest_2(){
        service.createCategory("Rent", TransactionType.EXPENSE);
        assertEquals(2, categoryList.size());
    }

    @Test
    void categoryIdTest(){
        String id = categoryList.get(0).getId();
        assertNotNull(service.getCategoryById(id));
    }

    @Test
    void categoryNameTest(){
        String id = categoryList.get(0).getId();
        assertEquals("Groceries", service.getCategoryById(id).getName());
        service.updateCategoryName(id, "Asian Market");
        assertEquals("Asian Market", service.getCategoryById(id).getName());
    }

    @Test
    void categoryTypeTest_1(){
        String id = categoryList.get(0).getId();
        assertEquals(TransactionType.EXPENSE, service.getCategoryById(id).getType());
    }

    @Test
    void categoryTypeTest_2(){
        assertEquals(1, service.getCategoryByType(TransactionType.EXPENSE).size());
        assertEquals(0, service.getCategoryByType(TransactionType.INCOME).size());
    } 

    @Test
    void categoryDeletionTest(){
        String id = categoryList.get(0).getId();
        service.deleteCategory(id);
        assertNull(service.getCategoryById(id));
    }
}
