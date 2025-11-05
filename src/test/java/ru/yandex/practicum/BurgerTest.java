package ru.yandex.practicum;

import org.junit.Test;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

public class BurgerTest {

    @Test
    public void setBunsAssignsBunCorrectly() {
        Bun bunMock = Mockito.mock(Bun.class);
        Burger burger = new Burger();

        burger.setBuns(bunMock);

        assertEquals(bunMock, burger.bun);
    }

    @Test
    public void addIngredientAddsIngredientToList1() {
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.addIngredient(ingredientMock);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void addIngredientAddsIngredientToList2() {
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.addIngredient(ingredientMock);

        assertEquals(ingredientMock, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientRemovesIngredientByIndex() {
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();
        burger.addIngredient(ingredientMock);

        burger.removeIngredient(0);

        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void moveIngredientMovesIngredientToNewIndex() {
        Ingredient ingredient1 = Mockito.mock(Ingredient.class);
        Ingredient ingredient2 = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        burger.moveIngredient(0, 1);

        assertEquals(ingredient1, burger.ingredients.get(1));
    }

    @Test
    public void getPriceReturnsCorrectPrice() {
        Bun bunMock = Mockito.mock(Bun.class);
        Ingredient ingredientMock1 = Mockito.mock(Ingredient.class);
        Ingredient ingredientMock2 = Mockito.mock(Ingredient.class);

        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock1.getPrice()).thenReturn(50f);
        when(ingredientMock2.getPrice()).thenReturn(30f);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock1);
        burger.addIngredient(ingredientMock2);

        float expected = 100 * 2 + 50 + 30;

        assertEquals(expected, burger.getPrice(), 0.01f);
    }

    @Test
    public void getPriceCallsBunAndIngredientGetPriceMethods1() {
        Bun bunMock = Mockito.mock(Bun.class);
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);

        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock.getPrice()).thenReturn(50f);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        burger.getPrice();


        verify(bunMock, times(1)).getPrice();
    }

    @Test
    public void getPriceCallsBunAndIngredientGetPriceMethods2() {
        Bun bunMock = Mockito.mock(Bun.class);
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);

        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock.getPrice()).thenReturn(50f);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        burger.getPrice();

        verify(ingredientMock, times(1)).getPrice();
    }

    @Test
    public void getReceiptReturnsCorrectFormat() {
        Bun bunMock = Mockito.mock(Bun.class);
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);

        when(bunMock.getName()).thenReturn("white bun");
        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredientMock.getName()).thenReturn("chili sauce");
        when(ingredientMock.getPrice()).thenReturn(50f);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== white bun ====)"));
    }

    @Test
    public void getReceiptReturnsCorrectFormat1() {
        Bun bunMock = Mockito.mock(Bun.class);
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);

        when(bunMock.getName()).thenReturn("white bun");
        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredientMock.getName()).thenReturn("chili sauce");
        when(ingredientMock.getPrice()).thenReturn(50f);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= sauce chili sauce ="));

    }

    @Test
    public void getReceiptReturnsCorrectFormat2() {
        Bun bunMock = Mockito.mock(Bun.class);
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);

        when(bunMock.getName()).thenReturn("white bun");
        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredientMock.getName()).thenReturn("chili sauce");
        when(ingredientMock.getPrice()).thenReturn(50f);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("Price:"));
    }

}
