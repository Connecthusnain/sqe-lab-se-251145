package com.sqelab.lab05;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ShoppingCartTest {
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    @Test
    @DisplayName("Adding an item updates the count and total")
    void addsItem() {
        cart.addItem("Pen", 20, 2);
        assertAll(
            () -> assertEquals(2, cart.getItemCount()),
            () -> assertEquals(40, cart.getTotal(), 0.001)
        );
    }

    @Test
    void addsQuantityWhenNameMatches() {
        cart.addItem("Pen", 20, 2);
        cart.addItem("Pen", 20, 3);
        assertAll(
            () -> assertEquals(5, cart.getItemCount()),
            () -> assertEquals(100, cart.getTotal(), 0.001)
        );
    }

    @ParameterizedTest
    @CsvSource({"'', 20, 1", "' ', 20, 1", "Pen, 0, 1", "Pen, -1, 1",
                "Pen, 20, 0", "Pen, 20, -1"})
    void rejectsInvalidItems(String name, double price, int quantity) {
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(name, price, quantity));
        assertEquals(0, cart.getItemCount());
    }

    @Test
    void totalsMultipleItems() {
        cart.addItem("Pen", 20, 2);
        cart.addItem("Notebook", 100, 3);
        assertAll(
            () -> assertEquals(340, cart.getTotal(), 0.001),
            () -> assertEquals(5, cart.getItemCount())
        );
    }

    @ParameterizedTest
    @CsvSource({"0, 200", "25, 150", "50, 100"})
    void appliesValidDiscount(double percent, double expectedTotal) {
        cart.addItem("Notebook", 200, 1);
        cart.applyDiscount(percent);
        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    @ParameterizedTest
    @CsvSource({"-1", "51"})
    void rejectsInvalidDiscount(double percent) {
        cart.addItem("Notebook", 200, 1);
        assertThrows(IllegalArgumentException.class, () -> cart.applyDiscount(percent));
        assertEquals(200, cart.getTotal(), 0.001);
    }

    @Test
    void removesExistingItem() {
        cart.addItem("Pen", 20, 2);
        cart.addItem("Notebook", 100, 1);
        assertTrue(cart.removeItem("Pen"));
        assertAll(
            () -> assertEquals(1, cart.getItemCount()),
            () -> assertEquals(100, cart.getTotal(), 0.001)
        );
    }

    @Test
    void returnsFalseForMissingItem() {
        assertFalse(cart.removeItem("Pen"));
        assertEquals(0, cart.getItemCount());
    }
}
