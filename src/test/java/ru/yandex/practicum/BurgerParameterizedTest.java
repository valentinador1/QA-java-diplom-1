package ru.yandex.practicum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerParameterizedTest {
    private final float bunPrice;
    private final float ingredientPrice;
    private final int ingredientCount;
    private final float expectedTotal;

    public BurgerParameterizedTest(float bunPrice, float ingredientPrice, int ingredientCount, float expectedTotal) {
        this.bunPrice = bunPrice;
        this.ingredientPrice = ingredientPrice;
        this.ingredientCount = ingredientCount;
        this.expectedTotal = expectedTotal;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getData() {
        return Arrays.asList(new Object[][]{
                {100f, 50f, 1, 250f},
                {200f, 100f, 2, 600f},
                {50f, 25f, 3, 175f}
        });
    }

    @Test
    public void getPriceReturnsExpectedTotalForDifferentBunAndIngredients() {
        Bun bunMock = Mockito.mock(Bun.class);
        when(bunMock.getPrice()).thenReturn(bunPrice);

        Ingredient ingredientMock = Mockito.mock(Ingredient.class);
        when(ingredientMock.getPrice()).thenReturn(ingredientPrice);

        Burger burger = new Burger();
        burger.setBuns(bunMock);

        for (int i = 0; i < ingredientCount; i++) {
            burger.addIngredient(ingredientMock);
        }

        float actual = burger.getPrice();

        assertEquals(expectedTotal, actual, 0.01f);
    }
}
