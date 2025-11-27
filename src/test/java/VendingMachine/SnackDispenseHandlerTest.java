package VendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SnackDispenseHandlerTest {

    private VendingMachine machine;
    private SnackDispenseHandler head;

    @BeforeEach
    void setUp() {
        machine = new VendingMachine();

        machine.addSnack(new Snack("Coke", 1.50, 1));
        machine.addSnack(new Snack("KitKat", 1.00, 1));
        machine.addSnack(new Snack("Snickers", 1.00, 0));

        SnackDispenseHandler coke = new SnackDispenseHandler("Coke");
        SnackDispenseHandler kitkat = new SnackDispenseHandler("KitKat");
        SnackDispenseHandler snickers = new SnackDispenseHandler("Snickers");

        coke.setNextHandler(kitkat);
        kitkat.setNextHandler(snickers);

        head = coke;
        machine.setSnackDispenseHandler(head);
    }

    @Test
    void matchingHandlerDispensesSnackAndResetsMachine() {
        Snack coke = machine.getSnack("Coke");
        assertEquals(1, coke.getQuantity());
        machine.setSelectedSnack(coke);
        machine.setCurrentBalance(2.00);
        machine.setState(new DispensingState());
        head.handle("Coke", machine);
        assertEquals(0, coke.getQuantity());
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void requestHandledByLaterHandlerInChain() {
        Snack kitkat = machine.getSnack("KitKat");
        assertEquals(1, kitkat.getQuantity());
        machine.setSelectedSnack(kitkat);
        machine.setCurrentBalance(1.00);
        machine.setState(new DispensingState());
        head.handle("KitKat", machine);
        assertEquals(0, kitkat.getQuantity());
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }

    @Test
    void outOfStockSnackDoesNotChangeQuantityAndRefunds() {
        Snack snickers = machine.getSnack("Snickers");
        assertEquals(0, snickers.getQuantity());
        machine.setSelectedSnack(snickers);
        machine.setCurrentBalance(1.00);
        machine.setState(new DispensingState());
        head.handle("Snickers", machine);
        assertEquals(0, snickers.getQuantity());
        assertTrue(machine.getState() instanceof IdleState);
        assertNull(machine.getSelectedSnack());
        assertEquals(0.0, machine.getCurrentBalance(), 0.0001);
    }
}
