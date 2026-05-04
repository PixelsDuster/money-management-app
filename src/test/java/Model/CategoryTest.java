package Model;

import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CategoryTest {
    Category category;

    @BeforeAll
    void init(){
        category = new Category("Groceries", TransactionType.EXPENSE);
    }

    @Test
    void categoryIdTest(){
        assertNotNull(category.getId());
    }

    @Test
    void categoryNameTest_1(){
        assertEquals("Groceries", category.getName());
    }

    @Test
    void categoryNameTest_2(){
        category.setName("Rent");
        assertEquals("Rent", category.getName());
    }

    @Test
    void categoryTypeTest(){
        assertEquals(TransactionType.EXPENSE, category.getType());
    }
}
