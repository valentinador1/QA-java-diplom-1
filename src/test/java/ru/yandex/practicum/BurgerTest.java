package ru.yandex.practicum;

import org.junit.Test;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.*;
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
    public void addIngredientAddsIngredientToListSize() {
        Ingredient ingredientMock = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.addIngredient(ingredientMock);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void addIngredientAddsIngredientToListIndex() {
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
        Ingredient firstIngredient = Mockito.mock(Ingredient.class);
        Ingredient secondIngredient = Mockito.mock(Ingredient.class);
        Burger burger = new Burger();

        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        burger.moveIngredient(0, 1);

        assertEquals(firstIngredient, burger.ingredients.get(1));
    }

    @Test
    public void getPriceReturnsCorrectPrice() {
        Bun bunMock = Mockito.mock(Bun.class);
        Ingredient firstIngredientMock = Mockito.mock(Ingredient.class);
        Ingredient secondIngredientMock = Mockito.mock(Ingredient.class);

        when(bunMock.getPrice()).thenReturn(100f);
        when(firstIngredientMock.getPrice()).thenReturn(50f);
        when(secondIngredientMock.getPrice()).thenReturn(30f);

        Burger burger = new Burger();
        burger.setBuns(bunMock);
        burger.addIngredient(firstIngredientMock);
        burger.addIngredient(secondIngredientMock);

        float expected = 100 * 2 + 50 + 30;

        assertEquals(expected, burger.getPrice(), 0.01f);
    }

    @Test
    public void getPriceCallsBunAndIngredientGetPriceMethodsBun() {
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
    public void getPriceCallsBunAndIngredientGetPriceMethodsIngredient() {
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


        String actual = burger.getReceipt();

        String expected = String.format("(==== white bun ====)%n= sauce chili sauce =%n(==== white bun ====)%n%nPrice: %f%n",250f);

        assertEquals(expected, actual);
    }

}








