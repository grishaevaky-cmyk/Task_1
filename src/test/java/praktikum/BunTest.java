package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

/**
 * Параметризованные тесты модели булочки.
 */
@RunWith(Parameterized.class)
public class BunTest {

    private final String name;
    private final float price;

    public BunTest(String name, float price) {
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters(name = "Булочка: {0}, цена: {1}")
    public static Object[][] getBunData() {
        return new Object[][]{
                {"black bun", 100f},
                {"white bun", 200f},
                {"red bun", 300f},
                {"", 0f},
                {"free bun", -1.5f},
        };
    }

    @Test
    public void getNameReturnsNameFromConstructor() {
        Bun bun = new Bun(name, price);

        assertEquals("Название булочки не совпадает с переданным в конструктор", name, bun.getName());
    }

    @Test
    public void getPriceReturnsPriceFromConstructor() {
        Bun bun = new Bun(name, price);

        assertEquals("Цена булочки не совпадает с переданной в конструктор", price, bun.getPrice(), 0f);
    }

}
