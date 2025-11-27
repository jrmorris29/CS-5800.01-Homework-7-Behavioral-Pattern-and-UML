package VendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SnackTest {

    private Snack snack;

    @BeforeEach
    void setUp() {
        snack = new Snack("Coke", 1.50, 2);
    }

    @Test
    void constructorSetsFields() {
        assertEquals("Coke", snack.getName());
        assertEquals(1.50, snack.getPrice(), 0.0001);
        assertEquals(2, snack.getQuantity());
    }

    @Test
    void decrementQuantityReducesUntilZero() {
        snack.decrementQuantity();
        assertEquals(1, snack.getQuantity());
        snack.decrementQuantity();
        assertEquals(0, snack.getQuantity());
        snack.decrementQuantity();
        assertEquals(0, snack.getQuantity());
    }

    @Test
    void addQuantityIncreasesQuantity() {
        snack.addQuantity(3);
        assertEquals(5, snack.getQuantity());
    }
}
