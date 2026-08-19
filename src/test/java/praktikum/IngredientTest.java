package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

/**
 * Параметризованные тесты модели ингредиента.
 */
@RunWith(Parameterized.class)
public class IngredientTest {

    private final IngredientType type;
    private final String name;
    private final float price;

    public IngredientTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters(name = "Ингредиент: {0} {1}, цена: {2}")
    public static Object[][] getIngredientData() {
        return new Object[][]{
                {IngredientType.SAUCE, "hot sauce", 100f},
                {IngredientType.SAUCE, "sour cream", 200f},
                {IngredientType.FILLING, "cutlet", 100f},
                {IngredientType.FILLING, "dinosaur", 200f},
                {IngredientType.FILLING, "", 0f},
        };
    }

    @Test
    public void getTypeReturnsTypeFromConstructor() {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertEquals("Тип ингредиента не совпадает с переданным в конструктор", type, ingredient.getType());
    }

    @Test
    public void getNameReturnsNameFromConstructor() {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertEquals("Название ингредиента не совпадает с переданным в конструктор", name, ingredient.getName());
    }

    @Test
    public void getPriceReturnsPriceFromConstructor() {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertEquals("Цена ингредиента не совпадает с переданной в конструктор", price, ingredient.getPrice(), 0f);
    }

}
