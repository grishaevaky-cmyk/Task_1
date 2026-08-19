package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

/**
 * Параметризованные тесты перечисления с типами ингредиентов.
 */
@RunWith(Parameterized.class)
public class IngredientTypeTest {

    private final String name;
    private final IngredientType expectedType;

    public IngredientTypeTest(String name, IngredientType expectedType) {
        this.name = name;
        this.expectedType = expectedType;
    }

    @Parameterized.Parameters(name = "Тип ингредиента: {0}")
    public static Object[][] getIngredientTypeData() {
        return new Object[][]{
                {"SAUCE", IngredientType.SAUCE},
                {"FILLING", IngredientType.FILLING},
        };
    }

    @Test
    public void valueOfReturnsExpectedType() {
        assertEquals("valueOf вернул неверный тип ингредиента", expectedType, IngredientType.valueOf(name));
    }

    @Test
    public void valuesContainsExpectedType() {
        assertEquals("Перечисление содержит неверный набор типов", 2, IngredientType.values().length);
        assertEquals("Тип ингредиента отсутствует в перечислении", expectedType,
                IngredientType.values()[expectedType.ordinal()]);
    }

}
