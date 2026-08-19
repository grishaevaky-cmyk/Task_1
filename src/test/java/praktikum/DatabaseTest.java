package praktikum;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

/**
 * Тесты каталога доступных булочек и ингредиентов.
 */
public class DatabaseTest {

    private Database database;

    @Before
    public void setUp() {
        database = new Database();
    }

    @Test
    public void availableBunsReturnsAllBunsFromDatabase() {
        List<Bun> buns = database.availableBuns();

        assertEquals("Неверное количество булочек в базе", 3, buns.size());
        assertEquals("Неверное название булочки", "black bun", buns.get(0).getName());
        assertEquals("Неверная цена булочки", 100f, buns.get(0).getPrice(), 0f);
    }

    @Test
    public void availableIngredientsReturnsAllIngredientsFromDatabase() {
        List<Ingredient> ingredients = database.availableIngredients();

        assertEquals("Неверное количество ингредиентов в базе", 6, ingredients.size());
        assertEquals("Неверный тип ингредиента", IngredientType.SAUCE, ingredients.get(0).getType());
        assertEquals("Неверное название ингредиента", "hot sauce", ingredients.get(0).getName());
        assertEquals("Неверный тип ингредиента", IngredientType.FILLING, ingredients.get(3).getType());
        assertEquals("Неверная цена ингредиента", 100f, ingredients.get(3).getPrice(), 0f);
    }

}
