package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

/**
 * Тесты сборки бургера.
 */
@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private static final float BUN_PRICE = 100f;
    private static final float SAUCE_PRICE = 200f;
    private static final float FILLING_PRICE = 300f;

    @Mock
    private Bun bun;

    @Mock
    private Ingredient sauce;

    @Mock
    private Ingredient filling;

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void setBunsSetsBunToBurger() {
        burger.setBuns(bun);

        assertSame("В бургер добавлена не та булочка", bun, burger.bun);
    }

    @Test
    public void addIngredientAddsIngredientToBurger() {
        burger.addIngredient(sauce);

        assertEquals("Список ингредиентов содержит неверное количество элементов", 1, burger.ingredients.size());
        assertSame("В бургер добавлен не тот ингредиент", sauce, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientRemovesIngredientByIndex() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.removeIngredient(0);

        assertEquals("Список ингредиентов содержит неверное количество элементов", 1, burger.ingredients.size());
        assertSame("Удалён не тот ингредиент", filling, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientFromBurgerWithSingleIngredientLeavesListEmpty() {
        burger.addIngredient(sauce);

        burger.removeIngredient(0);

        assertTrue("Список ингредиентов должен быть пустым", burger.ingredients.isEmpty());
    }

    @Test
    public void moveIngredientChangesIngredientOrder() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(1, 0);

        List<Ingredient> ingredients = burger.ingredients;
        assertSame("Ингредиент не перемещён на новую позицию", filling, ingredients.get(0));
        assertSame("Ингредиент не перемещён на новую позицию", sauce, ingredients.get(1));
    }

    @Test
    public void getPriceReturnsDoubleBunPricePlusIngredientsPrice() {
        when(bun.getPrice()).thenReturn(BUN_PRICE);
        when(sauce.getPrice()).thenReturn(SAUCE_PRICE);
        when(filling.getPrice()).thenReturn(FILLING_PRICE);

        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        float expectedPrice = BUN_PRICE * 2 + SAUCE_PRICE + FILLING_PRICE;
        assertEquals("Стоимость бургера рассчитана неверно", expectedPrice, burger.getPrice(), 0f);
    }

    @Test
    public void getPriceWithoutIngredientsReturnsDoubleBunPrice() {
        when(bun.getPrice()).thenReturn(BUN_PRICE);

        burger.setBuns(bun);

        assertEquals("Стоимость бургера без ингредиентов рассчитана неверно",
                BUN_PRICE * 2, burger.getPrice(), 0f);
    }

    @Test
    public void getReceiptReturnsReceiptWithBunAndIngredients() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(BUN_PRICE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getPrice()).thenReturn(SAUCE_PRICE);

        burger.setBuns(bun);
        burger.addIngredient(sauce);

        String expectedReceipt = String.format("(==== black bun ====)%n")
                + String.format("= sauce hot sauce =%n")
                + String.format("(==== black bun ====)%n")
                + String.format("%nPrice: %f%n", BUN_PRICE * 2 + SAUCE_PRICE);

        assertEquals("Чек сформирован неверно", expectedReceipt, burger.getReceipt());
    }

}
